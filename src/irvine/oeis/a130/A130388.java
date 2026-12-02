package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130388 Signature permutation of a Catalan automorphism: row 11 of A130401.
 * @author Gregory Morse
 */
public class A130388 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130388() {
    super(11, Traversal.REDRONI);
  }
}
