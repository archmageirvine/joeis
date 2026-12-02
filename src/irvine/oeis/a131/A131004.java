package irvine.oeis.a131;

import irvine.oeis.CatalanTreePermutation;

/**
 * A131004 Signature permutation of a Catalan automorphism: row 13 of A122287.
 * @author Gregory Morse
 */
public class A131004 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A131004() {
    super(13, Traversal.FORK_ENIPS);
  }
}
