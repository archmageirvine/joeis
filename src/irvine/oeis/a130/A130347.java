package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130347 Row 6 of A122203.
 * @author Gregory Morse
 */
public class A130347 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130347() {
    super(6, Traversal.SPINE);
  }
}
