package irvine.oeis.a152;

import irvine.oeis.a000.A000110;
import irvine.oeis.triangle.Eigentriangle;

/**
 * A152431 Eigentriangle, row sums = A000110, the Bell numbers.
 * @author Gregory Morse
 */
public class A152431 extends Eigentriangle {

  /** Construct the sequence. */
  public A152431() {
    super(1, new A000110().skip(1), Input.SUMS);
  }
}
