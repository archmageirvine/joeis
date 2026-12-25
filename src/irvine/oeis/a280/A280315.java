package irvine.oeis.a280;

import irvine.oeis.triangle.FareyFractionRanking;

/**
 * A280315 Denominator of Farey fractions sorted according to increasing k, with k = numerator + denominator. Fractions with same k are sorted in order of increasing denominator.
 * @author Gregory Morse
 */
public class A280315 extends FareyFractionRanking {
  /** Construct the sequence. */
  public A280315() {
    super(false, true);
  }
}
