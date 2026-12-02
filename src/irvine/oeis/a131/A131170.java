package irvine.oeis.a131;

import irvine.oeis.CatalanTreePermutation;

/**
 * A131170 Signature permutation of a Catalan automorphism: row 8 of A122286.
 * @author Gregory Morse
 */
public class A131170 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A131170() {
    super(8, Traversal.SPINE_ENIPS);
  }
}
