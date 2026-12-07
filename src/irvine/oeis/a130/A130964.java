package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130964 Signature permutation of a Catalan automorphism: row 14 of A130403.
 * @author Gregory Morse
 */
public class A130964 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130964() {
    super(14, Traversal.SPINE_REFLECTED_ENIPS);
  }
}
