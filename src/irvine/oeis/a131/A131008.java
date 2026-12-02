package irvine.oeis.a131;

import irvine.oeis.CatalanTreePermutation;

/**
 * A131008 Signature permutation of a Catalan automorphism: row 16 of A122287.
 * @author Gregory Morse
 */
public class A131008 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A131008() {
    super(16, Traversal.FORK_ENIPS);
  }
}
