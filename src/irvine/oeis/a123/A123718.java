package irvine.oeis.a123;

import irvine.oeis.CatalanTreePermutation;

/**
 * A123718 Signature permutation of a Catalan automorphism: row 253 of table A122204.
 * @author Gregory Morse
 */
public class A123718 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A123718() {
    super(A123503::transform, Traversal.ENIPS);
  }
}
