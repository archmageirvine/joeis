package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130998 Signature permutation of a Catalan automorphism: row 19 of A122287.
 * @author Gregory Morse
 */
public class A130998 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130998() {
    super(19, Traversal.FORK_ENIPS);
  }
}
