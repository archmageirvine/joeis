package irvine.oeis.a394;

import irvine.oeis.cons.RapidZetaSum;

/**
 * A394088 Decimal expansion of 1/zeta(2)^2 + Sum_{k&gt;=2} k * ((1/zeta(k)-1/zeta(k+1))^2).
 * @author Gregory Morse
 */
public class A394088 extends RapidZetaSum {

  /** Construct the sequence. */
  public A394088() {
    super(0, zeta(2).inverse().square(), 2, k -> zeta(k).inverse().subtract(zeta(k + 1).inverse()).square().multiply(k));
  }
}
