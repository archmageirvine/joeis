package irvine.oeis.a123;

import irvine.oeis.CatalanTreePermutation;

/**
 * A123715 Signature permutation of a Catalan automorphism: row 79361 of table A122203.
 * @author Gregory Morse
 */
public class A123715 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A123715() {
    super(A123492::transform, Traversal.SPINE);
  }
}
