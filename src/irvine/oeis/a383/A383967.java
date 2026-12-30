package irvine.oeis.a383;

import irvine.oeis.InventorySequence;

/**
 * A383967 Inventory sequence recording number of terms with 1,2,3,... decimal digits. Count until occurrence of a term = 0, whereupon reset the count; continue.
 * @author Gregory Morse
 */
public class A383967 extends InventorySequence {

  /** Construct the sequence. */
  public A383967() {
    super(1, k -> Integer.toString(k).length() - 1, true, false);
  }
}
