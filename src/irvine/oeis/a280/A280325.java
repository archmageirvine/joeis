package irvine.oeis.a280;

import irvine.math.q.Q;

/**
 * A280325 Deviations in hours between A280323 tropical years and A280324 synodic (lunar) months (rounded to nearest hour).
 * @author Georg Fischer, Gregory Morse
 */
public class A280325 extends A280323 {

  /** Construct the sequence. */
  public A280325() {
    super(q -> new Q(YEAR.multiply(q.den()).subtract(MONTH.multiply(q.num())).multiply(24), 1000000).round());
  }
}
