package irvine.oeis.a145;

import irvine.oeis.a000.A000930;
import irvine.oeis.triangle.Eigentriangle;

/**
 * A145580 Eigentriangle, row sums = A000930.
 * @author Gregory Morse
 */
public class A145580 extends Eigentriangle {

  /** Construct the sequence. */
  public A145580() {
    super(1, new A000930().skip(2), Input.SUMS);
  }
}
