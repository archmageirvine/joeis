package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130966 Signature permutation of a Catalan automorphism: row 16 of A130403.
 * @author Gregory Morse
 */
public class A130966 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130966() {
    super(16, Traversal.SPINE_REFLECTED_ENIPS);
  }
}
