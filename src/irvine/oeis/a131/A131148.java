package irvine.oeis.a131;

import irvine.oeis.CatalanTreePermutation;

/**
 * A131148 Signature permutation of a Catalan automorphism: row 4 of A122286.
 * @author Gregory Morse
 */
public class A131148 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A131148() {
    super(4, Traversal.SPINE_ENIPS);
  }
}
