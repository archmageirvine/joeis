package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130386 Signature permutation of a Catalan automorphism: row 4 of A130401.
 * @author Gregory Morse
 */
public class A130386 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130386() {
    super(4, Traversal.REDRONI);
  }
}
