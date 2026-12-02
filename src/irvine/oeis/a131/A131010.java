package irvine.oeis.a131;

import irvine.oeis.CatalanTreePermutation;

/**
 * A131010 Signature permutation of a Catalan automorphism: row 17 of A122287.
 * @author Gregory Morse
 */
public class A131010 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A131010() {
    super(17, Traversal.FORK_ENIPS);
  }
}
