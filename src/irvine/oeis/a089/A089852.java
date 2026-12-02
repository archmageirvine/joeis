package irvine.oeis.a089;

import irvine.oeis.CatalanTreePermutation;

/**
 * A089852 Involution of natural numbers induced by Catalan automorphism *A089852 acting on the binary trees/parenthesizations encoded by A014486/A063171.
 * @author Gregory Morse
 */
public class A089852 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A089852() {
    super(5, Traversal.LOCAL);
  }
}
