package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130342 Row 3 of A122204.
 * @author Gregory Morse
 */
public class A130342 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130342() {
    super(3, Traversal.ENIPS);
  }
}
