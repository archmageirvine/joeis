package irvine.oeis.a146;

import irvine.oeis.a000.A000931;
import irvine.oeis.triangle.Eigentriangle;

/**
 * A146973 Eigentriangle, row sums = A000931 starting with offset 3.
 * @author Gregory Morse
 */
public class A146973 extends Eigentriangle {

  /** Construct the sequence. */
  public A146973() {
    super(3, new A000931().skip(3), Input.SUMS);
  }
}
