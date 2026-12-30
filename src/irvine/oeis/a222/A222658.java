package irvine.oeis.a222;

import irvine.oeis.gf.ImplicitOrdinarySum;

/**
 * A222658 G.f. satisfies: A(x) = Sum_{n&gt;=0} x^n * Sum_{k=0..n} x^k * {[x^k] A(x)^n}.
 * @author Gregory Morse
 */
public class A222658 extends ImplicitOrdinarySum {

  /**
   * Construct the series.
   * @param power exponent multiplier
   */
  protected A222658(final int power) {
    super((k, s) -> RING.truncate(RING.pow(s, power * k), k));
  }

  /** Construct the sequence. */
  public A222658() {
    this(1);
  }
}
