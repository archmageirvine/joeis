package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130997 Signature permutation of a Catalan automorphism: row 14 of A122288.
 * @author Gregory Morse
 */
public class A130997 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130997() {
    super(14, Traversal.KROF_SPINE);
  }
}
