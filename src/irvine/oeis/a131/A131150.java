package irvine.oeis.a131;

import irvine.oeis.CatalanTreePermutation;

/**
 * A131150 Signature permutation of a Catalan automorphism: row 11 of A122286.
 * @author Gregory Morse
 */
public class A131150 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A131150() {
    super(11, Traversal.SPINE_ENIPS);
  }
}
