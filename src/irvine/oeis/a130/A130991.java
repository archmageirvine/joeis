package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130991 Signature permutation of a Catalan automorphism: row 10 of A122288.
 * @author Gregory Morse
 */
public class A130991 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130991() {
    super(10, Traversal.KROF_SPINE);
  }
}
