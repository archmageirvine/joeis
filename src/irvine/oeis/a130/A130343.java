package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130343 Row 4 of A122203.
 * @author Gregory Morse
 */
public class A130343 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130343() {
    super(4, Traversal.SPINE);
  }
}
