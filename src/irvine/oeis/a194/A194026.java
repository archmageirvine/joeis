package irvine.oeis.a194;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A194026 E.g.f.: Sum_{n&gt;=0} sinh(2^n*x)^n / 2^(n^2).
 * @author Gregory Morse
 */
public class A194026 extends Sequence0 {

  private final boolean mAlternating;
  private final Z[][] mRows = {{Z.ONE}, {Z.ONE}};
  private int mN = -1;

  /** Construct the sequence. */
  public A194026() {
    this(false);
  }

  /**
   * Construct the hyperbolic or trigonometric variant.
   * @param alternating whether to use sin rather than sinh
   */
  protected A194026(final boolean alternating) {
    mAlternating = alternating;
  }

  @Override
  public Z next() {
    final int n = ++mN;
    final int parity = n & 1;
    if (n >= 2) {
      final Z[] previous = mRows[parity];
      final Z[] row = new Z[previous.length + 1];
      // (sinh(x)^k)'' = k^2 sinh(x)^k + k(k-1) sinh(x)^(k-2).
      for (int j = 0; j < row.length; ++j) {
        final long k = 2L * j + parity;
        Z v = j < previous.length ? previous[j].multiply(k * k) : Z.ZERO;
        if (j > 0) {
          v = v.add(previous[j - 1].multiply(k * (k - 1)));
        }
        row[j] = v;
      }
      mRows[parity] = row;
    }
    Z result = Z.ZERO;
    final Z[] row = mRows[parity];
    for (int j = 0; j < row.length; ++j) {
      final long k = 2L * j + parity;
      final Z v = row[j].shiftLeft(k * (n - k));
      result = mAlternating && ((n - k) & 2) == 2 ? result.subtract(v) : result.add(v);
    }
    return result;
  }
}
