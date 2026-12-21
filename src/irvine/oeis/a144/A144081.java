package irvine.oeis.a144;

import irvine.oeis.a009.A009545;
import irvine.oeis.triangle.Eigentriangle;

/**
 * A144081 Eigentriangle generated from expansion of sin(x)*exp(x), row sums = (2^n - 1).
 * @author Gregory Morse
 */
public class A144081 extends Eigentriangle {

  /** Construct the sequence. */
  public A144081() {
    super(1, new A009545().skip(1), Input.COLUMN);
  }
}
