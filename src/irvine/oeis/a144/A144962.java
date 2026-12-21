package irvine.oeis.a144;

import irvine.oeis.a000.A000084;
import irvine.oeis.triangle.Eigentriangle;

/**
 * A144962 Eigentriangle, row sums = A000084.
 * @author Gregory Morse
 */
public class A144962 extends Eigentriangle {

  /** Construct the sequence. */
  public A144962() {
    super(1, new A000084(), Input.SUMS);
  }
}
