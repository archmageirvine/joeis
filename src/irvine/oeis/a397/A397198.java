package irvine.oeis.a397;

import irvine.oeis.cons.EulerAlternatingSum;

/**
 * A397198 Decimal expansion of Sum_{k&gt;=1} (-1)^(k+1)*H(2*k,4)/k, where H(k,4) = A007410(k)/A007480(k) is the k-th harmonic number of order 4.
 * @author Gregory Morse
 */
public class A397198 extends EulerAlternatingSum {

  /** Construct the sequence. */
  public A397198() {
    super(0, 1, 4, (k, h) -> h.apply(2 * k).divide(k));
  }
}
