package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130396 Signature permutation of a Catalan automorphism: row 19 of A130401.
 * @author Gregory Morse
 */
public class A130396 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130396() {
    super(19, Traversal.REDRONI);
  }
}
