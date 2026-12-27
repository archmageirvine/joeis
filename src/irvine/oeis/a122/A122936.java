package irvine.oeis.a122;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A122936 2-Round numbers: numbers n such that every number less than n and relatively prime to n has at most two prime factors (counting multiplicities).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A122936 extends FiniteSequence {

  /** Construct the sequence. */
  public A122936() {
    super(1, FINITE, new Z[0]);
    // For the first missing prime p, the smallest forbidden coprime
    // is p^3. From 17 onward the product of the preceding primes
    // exceeds p^3 (induct by Bertrand's postulate).
    for (int n = 1; n < 17 * 17 * 17; ++n) {
      int p = 2;
      while (n % p == 0) {
        p = Functions.NEXT_PRIME.i(p);
      }
      if (p * p * p >= n) {
        add(Z.valueOf(n));
      }
    }
  }
}
