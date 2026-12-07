package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130392 Signature permutation of a Catalan automorphism: row 9 of A130401.
 * @author Gregory Morse
 */
public class A130392 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130392() {
    super(9, Traversal.REDRONI);
  }
}
