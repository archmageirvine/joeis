package irvine.oeis.a090;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A090490 For n &gt; 1, a(n) is the least multiple of n that can be obtained by adding one digit to each end of a(n-1).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A090490 extends FiniteSequence {

  private static Z extend(final Z a, final int n) {
    final Z place = Z.TEN.pow(a.toString().length() + 1);
    for (Z t = a.multiply(10).add(place); t.compareTo(place.multiply(10)) < 0; t = t.add(place)) {
      final long d = (n - t.mod(n)) % n;
      if (d < 10) {
        return t.add(d);
      }
    }
    return null;
  }

  /** Construct the sequence. */
  public A090490() {
    super(1, FINITE, new Z[0]);
    Z a = Z.ONE;
    for (int n = 2; a != null; ++n) {
      add(a);
      a = extend(a, n);
    }
  }
}
