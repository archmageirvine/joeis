package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130365 Row 19 of A122203.
 * @author Gregory Morse
 */
public class A130365 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130365() {
    super(19, Traversal.SPINE);
  }
}
