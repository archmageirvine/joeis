package irvine.oeis.a342;

import irvine.oeis.InventorySequence;

/**
 * A342585 Inventory sequence: record the number of zeros thus far in the sequence, then the number of ones thus far, then the number of twos thus far and so on, until a zero is recorded; the inventory then starts again, recording the number of zeros.
 * far, then the number of twos thus far and so on, until a zero is recorded; the inventory then starts again,
 * recording the number of zeros.
 * @author Gregory Morse
 */
public class A342585 extends InventorySequence {

  /** Construct the sequence. */
  public A342585() {
    super(1, k -> k, true, false);
  }
}
