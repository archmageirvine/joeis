package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130382 Signature permutation of a Catalan automorphism: row 6 of A130401.
 * @author Gregory Morse
 */
public class A130382 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130382() {
    super(6, Traversal.REDRONI);
  }
}
