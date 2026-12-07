package irvine.oeis.a089;

import irvine.oeis.CatalanTreePermutation;

/**
 * A089850 Involution of natural numbers induced by Catalan automorphism *A089850 acting on the binary trees/parenthesizations encoded by A014486/A063171.
 * @author Gregory Morse
 */
public class A089850 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A089850() {
    super(3, Traversal.LOCAL);
  }
}
