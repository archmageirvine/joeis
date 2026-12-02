package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130398 Signature permutation of a Catalan automorphism: row 21 of A130401.
 * @author Gregory Morse
 */
public class A130398 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130398() {
    super(21, Traversal.REDRONI);
  }
}
