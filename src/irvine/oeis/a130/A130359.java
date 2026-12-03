package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130359 Row 15 of A122203.
 * @author Gregory Morse
 */
public class A130359 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130359() {
    super(15, Traversal.SPINE);
  }
}
