package irvine.oeis.a131;

import irvine.oeis.CatalanTreePermutation;

/**
 * A131162 Signature permutation of a Catalan automorphism: row 20 of A122286.
 * @author Gregory Morse
 */
public class A131162 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A131162() {
    super(20, Traversal.SPINE_ENIPS);
  }
}
