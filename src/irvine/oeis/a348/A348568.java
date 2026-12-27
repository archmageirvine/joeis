package irvine.oeis.a348;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a002.A002182;

/**
 * A348568 Highly composite numbers (A002182) such that the exponents of 2 and 3 in their prime factorization are equal.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A348568 extends FiniteSequence {

  /** Construct the sequence. */
  public A348568() {
    super(1, FINITE, new int[0]);
    // If both exponents are e >= 5, multiplying by 8/9 does not decrease tau.
    // For e <= 4, replacing one copy of p^k's prime p by 2^ceil(5/k)
    // does not decrease tau either. Hence p < 32, k <= 2 for p >= 5
    // and k = 1 for p >= 11.
    final Fast prime = new Fast();
    long bound = 6 * 6 * 6 * 6;
    for (long p = 5; p < 32; p = prime.nextPrime(p)) {
      bound *= p < 8 ? p * p : p;
    }
    final A002182 seq = new A002182();
    Z k;
    while ((k = seq.next()).compareTo(bound) <= 0) {
      if (k.getLowestSetBit() == Functions.VALUATION.i(k, 3)) {
        add(k);
      }
    }
  }
}
