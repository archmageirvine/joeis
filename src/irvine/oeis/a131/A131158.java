package irvine.oeis.a131;

import irvine.oeis.CatalanTreePermutation;

/**
 * A131158 Signature permutation of a Catalan automorphism: row 19 of A122286.
 * @author Gregory Morse
 */
public class A131158 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A131158() {
    super(19, Traversal.SPINE_ENIPS);
  }
}
