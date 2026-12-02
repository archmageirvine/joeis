package irvine.oeis.a089;

import irvine.oeis.CatalanTreePermutation;

/**
 * A089856 Involution of natural numbers induced by Catalan Automorphism *A089856 acting on the binary trees/parenthesizations encoded by A014486/A063171.
 * @author Gregory Morse
 */
public class A089856 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A089856() {
    super(10, Traversal.LOCAL);
  }
}
