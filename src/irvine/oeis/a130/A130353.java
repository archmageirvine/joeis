package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130353 Row 11 of A122203.
 * @author Gregory Morse
 */
public class A130353 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130353() {
    super(11, Traversal.SPINE);
  }
}
