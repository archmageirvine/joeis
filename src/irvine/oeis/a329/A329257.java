package irvine.oeis.a329;

import java.util.function.BiFunction;

import irvine.math.z.Z;
import irvine.oeis.recur.EarlierTermRecurrence;

/**
 * A329257 a(n) is the number of numbers k such that a(n-2*k) = a(n-k) and 0 &lt; n-2*k &lt; n-k &lt; n .
 * @author Gregory Morse
 */
public class A329257 extends EarlierTermRecurrence {

  protected A329257(final long initial, final BiFunction<Z, Long, Z> update) {
    super(1, new long[] {initial}, (n, a) -> {
      Z s = Z.valueOf(initial);
      for (long k = 1; 2 * k < n; ++k) {
        if (a.apply(n - k).equals(a.apply(n - 2 * k))) {
          s = update.apply(s, k);
        }
      }
      return s;
    });
  }

  /** Construct the sequence. */
  public A329257() {
    this(0, (s, k) -> s.add(1));
  }
}
