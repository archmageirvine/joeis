package irvine.oeis.a089;

import irvine.oeis.CatalanTreePermutation;

/**
 * A089858 Permutation of natural numbers induced by Catalan Automorphism *A089858 acting on the binary trees/parenthesizations encoded by A014486/A063171.
 * @author Gregory Morse
 */
public class A089858 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A089858() {
    super(13, Traversal.LOCAL);
  }
}
