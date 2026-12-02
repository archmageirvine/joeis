package irvine.oeis.a089;

import irvine.oeis.CatalanTreePermutation;

/**
 * A089863 Permutation of natural numbers induced by Catalan Automorphism *A089863 acting on the binary trees/parenthesizations encoded by A014486/A063171.
 * @author Gregory Morse
 */
public class A089863 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A089863() {
    super(21, Traversal.LOCAL);
  }
}
