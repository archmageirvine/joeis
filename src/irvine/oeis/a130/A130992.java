package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130992 Signature permutation of a Catalan automorphism: row 10 of A122287.
 * @author Gregory Morse
 */
public class A130992 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130992() {
    super(10, Traversal.FORK_ENIPS);
  }
}
