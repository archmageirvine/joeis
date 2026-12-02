package irvine.oeis.a131;

import irvine.oeis.CatalanTreePermutation;

/**
 * A131160 Signature permutation of a Catalan automorphism: row 21 of A122286.
 * @author Gregory Morse
 */
public class A131160 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A131160() {
    super(21, Traversal.SPINE_ENIPS);
  }
}
