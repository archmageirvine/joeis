package irvine.oeis.a125;

import irvine.math.function.Functions;
import irvine.oeis.LeastUnusedPositiveSequence;

/**
 * A125718 a(1)=1. a(n) = the smallest positive integer not occurring earlier in the sequence such that the n-th prime is congruent to a(n) (mod n).
 * @author Gregory Morse
 */
public class A125718 extends LeastUnusedPositiveSequence {

  private int mN = 0;

  @Override
  protected int select() {
    ++mN;
    return leastUnusedCongruent(Functions.PRIME.l(mN), mN);
  }
}
