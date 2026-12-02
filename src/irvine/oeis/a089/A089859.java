package irvine.oeis.a089;

import irvine.oeis.CatalanTreePermutation;

/**
 * A089859 Permutation of natural numbers induced by Catalan Automorphism *A089859 acting on the binary trees/parenthesizations encoded by A014486/A063171.
 * @author Gregory Morse
 */
public class A089859 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A089859() {
    super(15, Traversal.LOCAL);
  }
}
