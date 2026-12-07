package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130996 Signature permutation of a Catalan automorphism: row 18 of A122287.
 * @author Gregory Morse
 */
public class A130996 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130996() {
    super(18, Traversal.FORK_ENIPS);
  }
}
