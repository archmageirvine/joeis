package irvine.oeis.a131;

import irvine.oeis.CatalanTreePermutation;

/**
 * A131000 Signature permutation of a Catalan automorphism: row 21 of A122287.
 * @author Gregory Morse
 */
public class A131000 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A131000() {
    super(21, Traversal.FORK_ENIPS);
  }
}
