package irvine.oeis.a089;

import irvine.oeis.CatalanTreePermutation;

/**
 * A089853 Permutation of natural numbers induced by Catalan automorphism *A089853 acting on the binary trees/parenthesizations encoded by A014486/A063171.
 * @author Gregory Morse
 */
public class A089853 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A089853() {
    super(6, Traversal.LOCAL);
  }
}
