package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130341 Row 3 of A122203.
 * @author Gregory Morse
 */
public class A130341 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130341() {
    super(3, Traversal.SPINE);
  }
}
