package irvine.oeis.a089;

import irvine.oeis.CatalanTreePermutation;

/**
 * A089862 Permutation of natural numbers induced by Catalan automorphism *A089862 acting on the binary trees/parenthesizations encoded by A014486/A063171.
 * @author Gregory Morse
 */
public class A089862 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A089862() {
    super(20, Traversal.LOCAL);
  }
}
