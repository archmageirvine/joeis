package irvine.oeis.a259;

import irvine.math.z.Z;
import irvine.oeis.recur.EarlierTermRecurrence;

/**
 * A259870 a(0)=0, a(1)=1; a(n) = n*a(n-1) + (n-2)*a(n-2) - Sum_{j=1..n-1} a(j)*a(n-j).
 * @author Gregory Morse
 */
public class A259870 extends EarlierTermRecurrence {

  // Convolutions below omit both endpoints. The endpoint contribution
  // of the second convolution is included in the coefficient of a(n-1).
  protected A259870(final int offset, final long[] initial, final int shift, final int weight, final int previous) {
    super(offset, initial, (n, a) -> {
      Z sum = a.apply(n - 1).multiply(n + shift);
      if (n > 2) {
        sum = sum.add(a.apply(n - 2).multiply(n - 2));
      }
      for (long k = 1; k < n; ++k) {
        sum = sum.add(a.apply(k).multiply(a.apply(n - k)).multiply(weight));
        if (previous != 0 && k < n - 1) {
          sum = sum.add(a.apply(k).multiply(a.apply(n - 1 - k)).multiply(previous));
        }
      }
      return sum;
    });
  }

  /** Construct the sequence. */
  public A259870() {
    this(0, new long[] {0, 1}, 0, -1, 0);
  }
}
