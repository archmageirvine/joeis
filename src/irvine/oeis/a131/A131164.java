package irvine.oeis.a131;

import irvine.oeis.CatalanTreePermutation;

/**
 * A131164 Signature permutation of a Catalan automorphism: row 13 of A122286.
 * @author Gregory Morse
 */
public class A131164 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A131164() {
    super(13, Traversal.SPINE_ENIPS);
  }
}
