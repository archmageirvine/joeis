package irvine.oeis.a365;

import irvine.oeis.cons.RapidZetaSum;

/**
 * A365959 Decimal expansion of Sum_{k&gt;=2} zeta(k)/k^2.
 * @author Gregory Morse
 */
public class A365959 extends RapidZetaSum {

  /** Construct the sequence. */
  public A365959() {
    super(0, zeta(2).subtract(1), 2, k -> zeta(k).subtract(1).divide((long) k * k));
  }
}
