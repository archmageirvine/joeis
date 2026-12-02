package irvine.oeis.a131;

import irvine.oeis.CatalanTreePermutation;

/**
 * A131006 Signature permutation of a Catalan automorphism: row 14 of A122287.
 * @author Gregory Morse
 */
public class A131006 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A131006() {
    super(14, Traversal.FORK_ENIPS);
  }
}
