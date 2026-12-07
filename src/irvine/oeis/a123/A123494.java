package irvine.oeis.a123;

import irvine.oeis.CatalanTreePermutation;

/**
 * A123494 Signature permutation of a Catalan automorphism: row 79361 of table A122202.
 * @author Gregory Morse
 */
public class A123494 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A123494() {
    super(A123492::transform, Traversal.KROF);
  }
}
