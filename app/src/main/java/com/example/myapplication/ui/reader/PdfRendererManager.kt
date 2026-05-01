package com.example.myapplication.ui.reader

import android.graphics.Bitmap
import android.graphics.pdf.PdfRenderer
import android.os.ParcelFileDescriptor
import java.io.File
import java.io.IOException

class PdfRendererManager {
    private var parcelFileDescriptor: ParcelFileDescriptor? = null
    private var pdfRenderer: PdfRenderer? = null
    private var currentPage: PdfRenderer.Page? = null

    fun openPdf(file: File): Int {
        return try {
            parcelFileDescriptor = ParcelFileDescriptor.open(file, ParcelFileDescriptor.MODE_READ_ONLY)
            parcelFileDescriptor?.let {
                pdfRenderer = PdfRenderer(it)
                pdfRenderer?.pageCount ?: 0
            } ?: 0
        } catch (e: IOException) {
            e.printStackTrace()
            0
        }
    }

    fun getPageCount(): Int = pdfRenderer?.pageCount ?: 0

    fun renderPage(pageIndex: Int): Bitmap? {
        if (pdfRenderer == null || pageIndex < 0 || pageIndex >= getPageCount()) return null

        try {
            currentPage?.close()
            currentPage = pdfRenderer?.openPage(pageIndex)
            
            currentPage?.let { page ->
                val bitmap = Bitmap.createBitmap(page.width, page.height, Bitmap.Config.ARGB_8888)
                page.render(bitmap, null, null, PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY)
                return bitmap
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return null
    }

    fun close() {
        try {
            currentPage?.close()
            pdfRenderer?.close()
            parcelFileDescriptor?.close()
        } catch (e: Exception) {
            e.printStackTrace()
        } finally {
            currentPage = null
            pdfRenderer = null
            parcelFileDescriptor = null
        }
    }
}
