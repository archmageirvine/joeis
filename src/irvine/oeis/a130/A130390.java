package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130390 Signature permutation of a Catalan automorphism: row 10 of A130401.
 * @author Gregory Morse
 */
public class A130390 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130390() {
    super(10, Traversal.REDRONI);
  }
}
