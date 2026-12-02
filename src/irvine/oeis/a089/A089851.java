package irvine.oeis.a089;

import irvine.oeis.CatalanTreePermutation;

/**
 * A089851 Permutation of natural numbers induced by Catalan automorphism *A089851 acting on the binary trees/parenthesizations encoded by A014486/A063171.
 * @author Gregory Morse
 */
public class A089851 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A089851() {
    super(4, Traversal.LOCAL);
  }
}
