package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130361 Row 16 of A122203.
 * @author Gregory Morse
 */
public class A130361 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130361() {
    super(16, Traversal.SPINE);
  }
}
