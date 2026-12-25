package irvine.oeis.a093;

import irvine.oeis.triangle.FareyRowStatistics;

/**
 * A093627 a(n) = lcm(1,2,3,...,n) * (sum of Farey fractions of order n).
 * @author Gregory Morse
 */
public class A093627 extends FareyRowStatistics {
  /** Construct the sequence. */
  public A093627() {
    super(1);
  }
}
