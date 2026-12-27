package irvine.oeis.a105;

import java.util.function.IntUnaryOperator;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A105327 Numbers n such that pi(n)=pi(d_1!)+pi(d_2!)+...+pi(d_k!) where d_1 d_2 ...d_k is the decimal expansion of n.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A105327 extends FiniteSequence {

  /**
   * Construct the sequence.
   * @param limit exclusive bound
   * @param function contribution of one digit
   */
  protected A105327(final int limit, final IntUnaryOperator function) {
    super(1, FINITE, new Z[0]);
    final int[] weight = new int[10];
    for (int d = 0; d < weight.length; ++d) {
      weight[d] = function.applyAsInt(d);
    }
    final Fast prime = new Fast();
    long p = 2;
    int pi = 0;
    for (int n = 0; n < limit; ++n) {
      if (n == p) {
        ++pi;
        p = prime.nextPrime(p);
      }
      int sum = 0;
      int m = n;
      do {
        sum += weight[m % 10];
        m /= 10;
      } while (m != 0);
      if (sum == pi) {
        add(Z.valueOf(n));
      }
    }
  }

  /** Construct the sequence. */
  public A105327() {
    // For eight or more digits, pi(n) > n/log(n) exceeds the digit sum.
    this(10000000, d -> Functions.PRIME_PI.i(Functions.FACTORIAL.l(d)));
  }
}
