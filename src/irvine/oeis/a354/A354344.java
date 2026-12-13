package irvine.oeis.a354;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A354344 a(n) = 1 if n is x * A005383(i), where x is either 2, 3, 8, 9 or 15 and i &gt; 2 [i.e., A005383(i) &gt; 5], otherwise 0.
 * @author Gregory Morse
 */
public class A354344 extends LambdaSequence {

  private static final Fast PRIMES = new Fast();

  /**
   * Test membership in the Golomb family indexed by A005383.
   * @param n integer
   * @return true for a qualifying product
   */
  public static boolean matches(final Z n) {
    for (final int m : new int[] {2, 3, 8, 9, 15}) {
      if (n.mod(m) == 0) {
        final Z p = n.divide(m);
        if (p.compareTo(Z.FIVE) > 0 && PRIMES.isPrime(p) && PRIMES.isPrime(p.add(1).divide2())) {
          return true;
        }
      }
    }
    return false;
  }

  /** Construct the sequence. */
  public A354344() {
    super(1, n -> matches(Z.valueOf(n)) ? Z.ONE : Z.ZERO);
  }
}
