package irvine.oeis.a089;

import irvine.oeis.CatalanTreePermutation;

/**
 * A089860 Permutation of natural numbers induced by Catalan automorphism *A089860 acting on the binary trees/parenthesizations encoded by A014486/A063171.
 * @author Gregory Morse
 */
public class A089860 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A089860() {
    super(16, Traversal.LOCAL);
  }
}
