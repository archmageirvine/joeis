package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130367 Row 20 of A122203.
 * @author Gregory Morse
 */
public class A130367 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130367() {
    super(20, Traversal.SPINE);
  }
}
