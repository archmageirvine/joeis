package irvine.oeis.a279;

import irvine.oeis.triangle.FareyFractionRanking;

/**
 * A279783 Denominator of Farey fractions sorted according to increasing k, with k = numerator^2 + denominator^2. Fractions with same k are sorted in order of increasing denominator.
 * @author Gregory Morse
 */
public class A279783 extends FareyFractionRanking {
  /** Construct the sequence. */
  public A279783() {
    super(true, true);
  }
}
