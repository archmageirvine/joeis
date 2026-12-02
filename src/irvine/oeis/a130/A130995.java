package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130995 Signature permutation of a Catalan automorphism: row 13 of A122288.
 * @author Gregory Morse
 */
public class A130995 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130995() {
    super(13, Traversal.KROF_SPINE);
  }
}
