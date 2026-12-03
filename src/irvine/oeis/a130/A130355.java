package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130355 Row 13 of A122203.
 * @author Gregory Morse
 */
public class A130355 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130355() {
    super(13, Traversal.SPINE);
  }
}
