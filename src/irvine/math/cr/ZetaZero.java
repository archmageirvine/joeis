package irvine.math.cr;

import irvine.math.z.Z;

/**
 * Ordinate of one of the first four nontrivial zeros of the Riemann zeta function.
 * @author Gregory Morse
 */
public final class ZetaZero extends CR {

  private final int mStart;

  /**
   * Construct the ordinate.
   * @param index zero number (1 to 4)
   */
  public ZetaZero(final int index) {
    if (index < 1 || index > 4) {
      throw new IllegalArgumentException();
    }
    mStart = new int[] {14, 21, 25, 30}[index - 1];
  }

  // log(k) - log(k-1) = 2 atanh(1/(2k-1)). Compute once per precision.
  private static Z[] logs(final int n, final int bits) {
    final Z[] logs = new Z[n + 1];
    logs[1] = Z.ZERO;
    for (int k = 2; k <= n; ++k) {
      final long d = 2L * k - 1;
      Z sum = logs[k - 1];
      Z term = Z.ONE.shiftLeft(bits + 1).divide(d);
      for (long j = 1; !term.isZero(); j += 2) {
        sum = sum.add(term.divide(j));
        term = term.divide(d * d);
      }
      logs[k] = sum;
    }
    return logs;
  }

  // Newton iteration on the imaginary part of eta(1/2 + it). All four roots
  // are simple for this component. Use the first n Euler differences,
  // collected by k with weights 2^-n Sum_{j=k..n} binomial(n,j).
  private Z refine(final Z t, final int bits, final Z[] logs) {
    final int n = bits + 64;
    final Z unit = Z.ONE.shiftLeft(bits);
    Z weight = Z.ONE.shiftLeft(n);
    Z binomial = Z.ONE;
    Z value = Z.ZERO;
    Z derivative = Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      weight = weight.subtract(binomial);
      binomial = binomial.multiply(n - k + 1).divide(k);
      if (k > 1) {
        final Z log = logs[k];
        final Z w = weight.shiftLeft(2L * bits - n).divide(Z.valueOf(k).shiftLeft(2L * bits).sqrt());
        // Compute sine and cosine together by Taylor expansion and doubling.
        final int halves = 8 + Integer.SIZE - Integer.numberOfLeadingZeros(n);
        final Z angle = t.multiply(log).shiftRight(bits + halves);
        Z sin = angle;
        Z cos = unit;
        Z term = angle;
        for (long j = 2; !term.isZero(); j += 2) {
          term = term.multiply(angle).shiftRight(bits).divide(j).negate();
          cos = cos.add(term);
          term = term.multiply(angle).shiftRight(bits).divide(j + 1);
          sin = sin.add(term);
        }
        for (int j = 0; j < halves; ++j) {
          sin = sin.multiply(cos).shiftRight(bits - 1);
          cos = cos.square().shiftRight(bits - 1).subtract(unit);
        }
        value = value.signedAdd((k & 1) == 0, w.multiply(sin));
        derivative = derivative.signedAdd((k & 1) == 0, w.multiply(cos).multiply(log));
      }
    }
    return t.subtract(value.shiftLeft(2L * bits).divide(derivative));
  }

  private int mKnown = 0;
  private Z mRoot;

  @Override
  protected Z approximate(final int precision) {
    final int target = Math.max(64, -precision + 16);
    int known = mKnown;
    Z t = known == 0 ? Z.valueOf(mStart) : mRoot;
    while (known < target) {
      final int next = known == 0 ? 64 : 2 * known;
      final int bits = next + 64 + 4 * (Integer.SIZE - Integer.numberOfLeadingZeros(next));
      t = t.shiftLeft(bits - known);
      final Z[] logs = logs(bits + 64, bits);
      do {
        final Z prev = t;
        t = refine(t, bits, logs);
        if (t.subtract(prev).abs().bitLength() < bits - next - 4) {
          break;
        }
      } while (true);
      t = scale(t, next - bits);
      known = next;
    }
    mRoot = t;
    mKnown = known;
    return scale(t, -known - precision);
  }
}
