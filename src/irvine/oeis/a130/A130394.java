package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130394 Signature permutation of a Catalan automorphism: row 18 of A130401.
 * @author Gregory Morse
 */
public class A130394 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130394() {
    super(18, Traversal.REDRONI);
  }
}
