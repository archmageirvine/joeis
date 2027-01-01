package irvine.oeis.a210;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A210516 The length-1 of the Collatz (3k+1) sequence for all odd fractions and integers.
 * @author Gregory Morse
 */
public class A210516 extends BaseTriangle {

  private final int mSign;

  protected A210516(final int sign) {
    super(1, 1, 0);
    mSign = sign;
  }

  /** Construct the sequence. */
  public A210516() {
    this(1);
  }

  /**
   * Number of steps before the first repeated value, excluding that repetition.
   * @param numerator initial numerator
   * @param denominator positive odd denominator
   * @param unit stop at 1 or -1 instead of traversing the corresponding cycle
   * @return index of the last term, with the initial term indexed from zero
   */
  public static Z steps(final long numerator, final long denominator, final boolean unit) {
    // Reduction by an odd common divisor cannot change the parity of the numerator.
    final Z d = Z.valueOf(denominator);
    final Set<Z> seen = new HashSet<>();
    Z x = Z.valueOf(numerator);
    while (seen.add(x)) {
      if (unit && x.abs().equals(d)) {
        break;
      }
      x = x.isEven() ? x.divide2() : x.multiply(3).add(d);
    }
    return Z.valueOf(seen.size() - 1);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return steps(mSign * (n - k), 2L * k + 1, true);
  }
}
