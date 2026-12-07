package irvine.oeis.a131;

import irvine.oeis.CatalanTreePermutation;

/**
 * A131166 Signature permutation of a Catalan automorphism: row 14 of A122286.
 * @author Gregory Morse
 */
public class A131166 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A131166() {
    super(14, Traversal.SPINE_ENIPS);
  }
}
