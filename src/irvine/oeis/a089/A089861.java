package irvine.oeis.a089;

import irvine.oeis.CatalanTreePermutation;

/**
 * A089861 Permutation of natural numbers induced by Catalan Automorphism *A089861 acting on the binary trees/parenthesizations encoded by A014486/A063171.
 * @author Gregory Morse
 */
public class A089861 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A089861() {
    super(18, Traversal.LOCAL);
  }
}
