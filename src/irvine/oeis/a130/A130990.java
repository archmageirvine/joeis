package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130990 Signature permutation of a Catalan automorphism: row 11 of A122287.
 * @author Gregory Morse
 */
public class A130990 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130990() {
    super(11, Traversal.FORK_ENIPS);
  }
}
