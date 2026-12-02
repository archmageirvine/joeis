package irvine.oeis.a131;

import irvine.oeis.CatalanTreePermutation;

/**
 * A131172 Signature permutation of a Catalan automorphism: row 17 of A122286.
 * @author Gregory Morse
 */
public class A131172 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A131172() {
    super(17, Traversal.SPINE_ENIPS);
  }
}
