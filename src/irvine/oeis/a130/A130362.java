package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130362 Row 20 of A122204.
 * @author Gregory Morse
 */
public class A130362 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130362() {
    super(20, Traversal.ENIPS);
  }
}
