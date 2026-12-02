package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130930 Signature permutation of a Catalan automorphism: row 13 of A130401.
 * @author Gregory Morse
 */
public class A130930 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130930() {
    super(13, Traversal.REDRONI);
  }
}
