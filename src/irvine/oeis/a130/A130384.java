package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130384 Signature permutation of a Catalan automorphism: row 5 of A130401.
 * @author Gregory Morse
 */
public class A130384 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130384() {
    super(5, Traversal.REDRONI);
  }
}
