package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130934 Signature permutation of a Catalan automorphism: row 16 of A130401.
 * @author Gregory Morse
 */
public class A130934 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130934() {
    super(16, Traversal.REDRONI);
  }
}
