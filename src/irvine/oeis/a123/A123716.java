package irvine.oeis.a123;

import irvine.oeis.CatalanTreePermutation;

/**
 * A123716 Signature permutation of a Catalan automorphism: row 79361 of table A122204.
 * @author Gregory Morse
 */
public class A123716 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A123716() {
    super(A123492::transform, Traversal.ENIPS);
  }
}
