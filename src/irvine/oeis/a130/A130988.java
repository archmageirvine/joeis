package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130988 Signature permutation of a Catalan automorphism: row 8 of A122287.
 * @author Gregory Morse
 */
public class A130988 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130988() {
    super(8, Traversal.FORK_ENIPS);
  }
}
