package irvine.oeis.a120;

import irvine.oeis.CatalanTreePermutation;

/**
 * A120706 Permutation of natural numbers induced by the Catalan bijection gma120706 acting on the binary trees encoded by A014486/A063171.
 * @author Gregory Morse
 */
public class A120706 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A120706() {
    super(A120705::backward, Traversal.LOCAL);
  }
}
