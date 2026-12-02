package irvine.oeis.a131;

import irvine.oeis.CatalanTreePermutation;

/**
 * A131154 Signature permutation of a Catalan automorphism: row 9 of A122286.
 * @author Gregory Morse
 */
public class A131154 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A131154() {
    super(9, Traversal.SPINE_ENIPS);
  }
}
