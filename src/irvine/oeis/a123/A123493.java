package irvine.oeis.a123;

import irvine.oeis.CatalanTreePermutation;

/**
 * A123493 Signature permutation of a Catalan automorphism: row 79361 of table A122201.
 * @author Gregory Morse
 */
public class A123493 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A123493() {
    super(A123492::transform, Traversal.FORK);
  }
}
