package irvine.oeis.a089;

import irvine.oeis.CatalanTreePermutation;

/**
 * A089857 Permutation of natural numbers induced by Catalan Automorphism *A089857 acting on the binary trees/parenthesizations encoded by A014486/A063171.
 * @author Gregory Morse
 */
public class A089857 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A089857() {
    super(11, Traversal.LOCAL);
  }
}
