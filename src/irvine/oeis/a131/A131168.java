package irvine.oeis.a131;

import irvine.oeis.CatalanTreePermutation;

/**
 * A131168 Signature permutation of a Catalan automorphism: row 16 of A122286.
 * @author Gregory Morse
 */
public class A131168 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A131168() {
    super(16, Traversal.SPINE_ENIPS);
  }
}
