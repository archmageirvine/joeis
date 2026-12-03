package irvine.oeis.a246;

import irvine.oeis.triangle.PrimeShiftArray;

/**
 * A246275 Square array A246278 minus 1.
 * @author Gregory Morse
 */
public class A246275 extends PrimeShiftArray {

  /** Construct the sequence. */
  public A246275() {
    super(1, f -> f.product().subtract(1));
  }
}
