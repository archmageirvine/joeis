package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130985 Signature permutation of a Catalan automorphism: row 7 of A122288.
 * @author Gregory Morse
 */
public class A130985 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130985() {
    super(7, Traversal.KROF_SPINE);
  }
}
