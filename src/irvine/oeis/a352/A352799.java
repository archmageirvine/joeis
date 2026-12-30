package irvine.oeis.a352;

import irvine.oeis.InventorySequence;

/**
 * A352799 Inventory sequence of binary weights.
 * @author Gregory Morse
 */
public class A352799 extends InventorySequence {

  /** Construct the sequence. */
  public A352799() {
    super(0, Integer::bitCount, true, false);
  }
}
