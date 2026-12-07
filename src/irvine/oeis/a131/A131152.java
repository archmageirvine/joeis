package irvine.oeis.a131;

import irvine.oeis.CatalanTreePermutation;

/**
 * A131152 Signature permutation of a Catalan automorphism: row 10 of A122286.
 * @author Gregory Morse
 */
public class A131152 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A131152() {
    super(10, Traversal.SPINE_ENIPS);
  }
}
