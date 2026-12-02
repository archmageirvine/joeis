package irvine.oeis.a131;

import irvine.oeis.CatalanTreePermutation;

/**
 * A131146 Signature permutation of a Catalan automorphism: row 5 of A122286.
 * @author Gregory Morse
 */
public class A131146 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A131146() {
    super(5, Traversal.SPINE_ENIPS);
  }
}
