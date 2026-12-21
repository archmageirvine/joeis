package irvine.oeis.a144;

import irvine.oeis.a000.A000081;
import irvine.oeis.triangle.Eigentriangle;

/**
 * A144963 Eigentriangle, row sums = A000081 starting (1, 2, 4, 9, 20, 48, 115, ...).
 * @author Gregory Morse
 */
public class A144963 extends Eigentriangle {

  /** Construct the sequence. */
  public A144963() {
    super(1, new A000081().skip(2), Input.SUMS);
  }
}
