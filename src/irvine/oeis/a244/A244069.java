package irvine.oeis.a244;

import irvine.math.function.Functions;

/**
 * A244069 Consider a number of k digits n = d_(k)*10^(k-1) + d_(k-1)*10^(k-2) + \u2026 + d_(2)*10 + d_(1). Sequence lists the numbers n such that Sum_{i=1..k-1}{phi(Sum_{j=1..i}{d_(j)*10^(j-1)})} = Sum_{i=1..k-1}{sigma(Sum_{j=1..i}{d_(k-j+1)*10^(i-j)})} (see example below).
 * @author Gregory Morse
 */
public class A244069 extends A244068 {

  /** Construct the sequence. */
  public A244069() {
    super(Functions.PHI, Functions.SIGMA1);
  }
}
