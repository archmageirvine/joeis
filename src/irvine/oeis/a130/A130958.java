package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130958 Signature permutation of a Catalan automorphism: row 21 of A130403.
 * @author Gregory Morse
 */
public class A130958 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130958() {
    super(21, Traversal.SPINE_REFLECTED_ENIPS);
  }
}
