package irvine.oeis.partition;

import java.util.function.IntFunction;
import java.util.function.IntUnaryOperator;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Partitions into powers of a given base, evaluated at sparse arguments.
 * @author Gregory Morse
 */
public class RadixPartitions extends Sequence0 {

  private final IntUnaryOperator mBase;
  private final IntFunction<Z> mArgument;
  private int mN = -1;

  /**
   * Construct the sequence.
   * @param base radix as a function of the index
   * @param argument number to partition as a function of the index
   */
  public RadixPartitions(final IntUnaryOperator base, final IntFunction<Z> argument) {
    mBase = base;
    mArgument = argument;
  }

  // If P(x) = sum c[j] binomial(x,j), its sum from 0 to x uses binomial(x+1,j+1).
  private static Z sum(final Z[] c, final long x) {
    Z s = Z.ZERO;
    Z binomial = Z.ONE;
    for (int j = 0; j < c.length && j <= x; ++j) {
      binomial = binomial.multiply(x + 1 - j).divide(j + 1);
      s = s.add(c[j].multiply(binomial));
    }
    return s;
  }

  /**
   * Count partitions into distinct denominations 1, b, b^2, ... with unlimited multiplicities.
   * @param n number to partition
   * @param b base
   * @return number of partitions
   */
  public static Z count(final Z n, final int b) {
    if (b < 2) {
      return Z.ONE; // The only positive denomination is 1.
    }
    // p(n) = sum p(k), 0 <= k <= floor(n/b). In the weighted sum
    // sum P(m-k) p(k), replacing m by floor(m/b) changes P(x) to
    // sum P(i), 0 <= i <= b*x + m%b. Recover its coefficients by differences.
    Z m = n.divide(b);
    Z[] c = {Z.ONE};
    while (!m.isZero()) {
      final Z[] qr = m.divideAndRemainder(b);
      final int r = qr[1].intValueExact();
      m = qr[0];
      if (m.isZero()) {
        return sum(c, r);
      }
      final Z[] next = new Z[c.length + 1];
      for (int i = 0; i < next.length; ++i) {
        next[i] = sum(c, (long) b * i + r);
      }
      for (int i = 1; i < next.length; ++i) {
        for (int j = next.length - 1; j >= i; --j) {
          next[j] = next[j].subtract(next[j - 1]);
        }
      }
      c = next;
    }
    return Z.ONE;
  }

  @Override
  public Z next() {
    ++mN;
    return count(mArgument.apply(mN), mBase.applyAsInt(mN));
  }
}
