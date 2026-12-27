package irvine.oeis.a212;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a002.A002182;

/**
 * A212169 List of highly composite numbers (A002182) with an exponent in its prime factorization that is at least as great as the number of positive exponents; intersection of A002182 and A212165.
 * @author Georg Fischer, Gregory Morse
 */
public class A212169 extends FiniteSequence {

  /** Construct the sequence. */
  public A212169() {
    super(1, FINITE, new Z[0]);
    // If there are r prime factors, replacing ceil(e/2) copies of p by the next
    // unused prime q cannot decrease the number of divisors, so p^ceil(e/2) < q.
    // For r >= 9 this forces e < r (Nagura's bound, as in A212169).
    // For r <= 8 we have q <= 23, hence the number divides lcm(1,...,22)^2.
    long limit = 1;
    for (int k = 2; k < 23; ++k) {
      limit = Functions.LCM.l(limit, k);
    }
    final A002182 hcn = new A002182();
    Z n;
    while ((n = hcn.next()).compareTo(Z.valueOf(limit * limit)) <= 0) {
      if (n.getLowestSetBit() >= Functions.OMEGA.i(n)) {
        add(n);
      }
    }
  }
}
