package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130928 Signature permutation of a Catalan automorphism: row 20 of A130401.
 * @author Gregory Morse
 */
public class A130928 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130928() {
    super(20, Traversal.REDRONI);
  }
}
