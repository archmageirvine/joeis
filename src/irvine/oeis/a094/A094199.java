package irvine.oeis.a094;

import irvine.math.z.Z;
import irvine.oeis.recur.EarlierTermRecurrence;

/**
 * A094199 a(0) = -1/2; for n &gt; 0, a(n) = 2*(5*n-4)*(5*n-6)*a(n-1) + Sum_{k=1..n-1} a(k)*a(n-k).
 * @author Gregory Morse
 */
public class A094199 extends EarlierTermRecurrence {

  /** Construct the sequence. */
  public A094199() {
    super(1, new long[] {1}, (n, a) -> {
      Z sum = a.apply(n - 1).multiply(5 * n - 4).multiply(5 * n - 6).multiply2();
      for (long k = 1; k < n; ++k) {
        sum = sum.add(a.apply(k).multiply(a.apply(n - k)));
      }
      return sum;
    });
  }
}
