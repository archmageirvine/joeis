package irvine.oeis.a381;

import irvine.math.z.Z;
import irvine.oeis.recur.LeastUnusedMultipleSequence;

/**
 * A381139 a(1) = 1, a(2) = 2. Let j = a(n-1) and let d = A160995(j) be the smallest non-divisor of j which shares a prime factor with j. Then for n &gt; 2 a(n) is the smallest multiple of d which is not yet in the sequence.
 * @author Gregory Morse
 */
public class A381139 extends LeastUnusedMultipleSequence {

  /** Construct the sequence. */
  public A381139() {
    super(2);
  }

  @Override
  protected Z select(final Z h, final Z i, final Z j) {
    long d = 2;
    while (j.mod(d) == 0 || j.gcd(Z.valueOf(d)).isOne()) {
      ++d;
    }
    return multiple(Z.valueOf(d));
  }
}
