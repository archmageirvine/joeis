package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130932 Signature permutation of a Catalan automorphism: row 14 of A130401.
 * @author Gregory Morse
 */
public class A130932 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130932() {
    super(14, Traversal.REDRONI);
  }
}
