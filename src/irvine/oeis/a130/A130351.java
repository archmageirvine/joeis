package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130351 Row 10 of A122203.
 * @author Gregory Morse
 */
public class A130351 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130351() {
    super(10, Traversal.SPINE);
  }
}
