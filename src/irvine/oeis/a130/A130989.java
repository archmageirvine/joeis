package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130989 Signature permutation of a Catalan automorphism: row 9 of A122288.
 * @author Gregory Morse
 */
public class A130989 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130989() {
    super(9, Traversal.KROF_SPINE);
  }
}
