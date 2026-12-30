package irvine.oeis.a258;

import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A258202 Natural numbers n that have the property that starting from k = n, the fixed point of the map k -&gt; floor(tan(k)) is strictly positive, while the smallest number encountered during the iteration is strictly negative.
 * @author Gregory Morse
 */
public class A258202 extends FilterNumberSequence {

  static boolean accept(final long n, final boolean negative) {
    Z k = Z.valueOf(n);
    boolean seenNegative = false;
    while (!k.isZero()) {
      final Z next = A258020.step(k);
      if (next.equals(k)) {
        return k.signum() > 0 && seenNegative == negative;
      }
      k = next;
      seenNegative |= k.signum() < 0;
    }
    return false;
  }

  /** Construct the sequence. */
  public A258202() {
    super(1, 1, n -> accept(n, true));
  }
}
