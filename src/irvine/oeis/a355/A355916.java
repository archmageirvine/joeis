package irvine.oeis.a355;

import irvine.oeis.InventorySequence;

/**
 * A355916 Variant of Inventory Sequence A342585 where indices are also counted (long version).
 * @author Gregory Morse
 */
public class A355916 extends InventorySequence {

  /** Construct the sequence. */
  public A355916() {
    super(1, k -> k, true, true);
  }
}
