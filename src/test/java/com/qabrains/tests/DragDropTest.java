package com.qabrains.tests;

import com.qabrains.base.BaseTest;
import com.qabrains.pages.DragDropPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DragDropTest extends BaseTest {

    @Test
    public void testDragAndDrop() {
        driver.get("https://practice.qabrains.com/drag-drop");

        DragDropPage dragDropPage = new DragDropPage(driver);
        dragDropPage.dragAndDropItem();

      //  Assert.assertTrue(dragDropPage.isItemDropped(),
        //        "Item was not successfully dropped!");
    }
}