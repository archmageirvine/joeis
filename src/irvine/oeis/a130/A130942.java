package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130942 Signature permutation of a Catalan automorphism: row 4 of A130403.
 * @author Gregory Morse
 */
public class A130942 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130942() {
    super(4, Traversal.SPINE_REFLECTED_ENIPS);
  }
}
