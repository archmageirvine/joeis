package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130349 Row 9 of A122203.
 * @author Gregory Morse
 */
public class A130349 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130349() {
    super(9, Traversal.SPINE);
  }
}
