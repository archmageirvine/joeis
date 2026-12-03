package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130345 Row 5 of A122203.
 * @author Gregory Morse
 */
public class A130345 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130345() {
    super(5, Traversal.SPINE);
  }
}
