package irvine.oeis.a129;

import irvine.oeis.CatalanTreePermutation;
import irvine.oeis.a072.A072796;

/**
 * A129607 Signature-permutation of a Catalan automorphism: swap the left and right subtree of degree 2 general trees.
 * @author Gregory Morse
 */
public class A129607 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A129607() {
    super(s -> s.size() == 2 ? A072796.s072796(s) : s, Traversal.LOCAL);
  }
}
