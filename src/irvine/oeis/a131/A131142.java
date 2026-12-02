package irvine.oeis.a131;

import irvine.oeis.CatalanTreePermutation;

/**
 * A131142 Signature permutation of a Catalan automorphism: row 3 of A122286.
 * @author Gregory Morse
 */
public class A131142 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A131142() {
    super(3, Traversal.SPINE_ENIPS);
  }
}
