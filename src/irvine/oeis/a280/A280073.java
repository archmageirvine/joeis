package irvine.oeis.a280;

import irvine.oeis.triangle.FareyFractionRanking;

/**
 * A280073 Numerator of Farey fractions sorted according to increasing k, with k = numerator + denominator. Fractions with same k are sorted in order of increasing denominator.
 * @author Gregory Morse
 */
public class A280073 extends FareyFractionRanking {
  /** Construct the sequence. */
  public A280073() {
    super(false, false);
  }
}
