package irvine.oeis.a360;

import irvine.math.function.Functions;
import irvine.oeis.PrimeIndexStatistics;

/**
 * A360615 Denominator of the average distance between consecutive 0-prepended prime indices of n; a(1) = 0.
 * @author Gregory Morse
 */
public class A360615 extends PrimeIndexStatistics {

  /** Construct the sequence. */
  public A360615() {
    super(1, p -> p.length == 0 ? 0 : p.length / Functions.GCD.i(p.length, p[0]));
  }
}
