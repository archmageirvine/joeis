package irvine.oeis.a123;

import irvine.oeis.CatalanTreePermutation;

/**
 * A123717 Signature permutation of a Catalan automorphism: row 253 of table A122203.
 * @author Gregory Morse
 */
public class A123717 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A123717() {
    super(A123503::transform, Traversal.SPINE);
  }
}
