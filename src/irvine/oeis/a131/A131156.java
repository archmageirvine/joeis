package irvine.oeis.a131;

import irvine.oeis.CatalanTreePermutation;

/**
 * A131156 Signature permutation of a Catalan automorphism: row 18 of A122286.
 * @author Gregory Morse
 */
public class A131156 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A131156() {
    super(18, Traversal.SPINE_ENIPS);
  }
}
