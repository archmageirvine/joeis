package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130994 Signature permutation of a Catalan automorphism: row 9 of A122287.
 * @author Gregory Morse
 */
public class A130994 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130994() {
    super(9, Traversal.FORK_ENIPS);
  }
}
