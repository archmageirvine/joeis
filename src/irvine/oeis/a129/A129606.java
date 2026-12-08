package irvine.oeis.a129;

import irvine.oeis.CatalanTreePermutation;

/**
 * A129606 Signature-permutation of a Catalan automorphism, row 3613 of A089840.
 * @author Gregory Morse
 */
public class A129606 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A129606() {
    super(s -> A129605.rotate(s, true), Traversal.LOCAL);
  }
}
