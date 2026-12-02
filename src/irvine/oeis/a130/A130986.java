package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130986 Signature permutation of a Catalan automorphism: row 7 of A122287.
 * @author Gregory Morse
 */
public class A130986 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130986() {
    super(7, Traversal.FORK_ENIPS);
  }
}
