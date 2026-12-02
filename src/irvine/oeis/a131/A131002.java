package irvine.oeis.a131;

import irvine.oeis.CatalanTreePermutation;

/**
 * A131002 Signature permutation of a Catalan automorphism: row 20 of A122287.
 * @author Gregory Morse
 */
public class A131002 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A131002() {
    super(20, Traversal.FORK_ENIPS);
  }
}
