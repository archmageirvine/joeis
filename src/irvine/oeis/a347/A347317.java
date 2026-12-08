package irvine.oeis.a347;

import irvine.oeis.InventorySequence;

/**
 * A347317 An alternative version of the inventory sequence A342585: now a row only ends when a 0 is reached that would not be followed by any further terms.
 * would not be followed by any further terms.
 * @author Gregory Morse
 */
public class A347317 extends InventorySequence {

  /** Construct the sequence. */
  public A347317() {
    super(0, k -> k, false, false);
  }
}
