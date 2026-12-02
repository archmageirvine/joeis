package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130960 Signature permutation of a Catalan automorphism: row 20 of A130403.
 * @author Gregory Morse
 */
public class A130960 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130960() {
    super(20, Traversal.SPINE_REFLECTED_ENIPS);
  }
}
