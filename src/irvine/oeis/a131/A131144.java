package irvine.oeis.a131;

import irvine.oeis.CatalanTreePermutation;

/**
 * A131144 Signature permutation of a Catalan automorphism: row 6 of A122286.
 * @author Gregory Morse
 */
public class A131144 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A131144() {
    super(6, Traversal.SPINE_ENIPS);
  }
}
