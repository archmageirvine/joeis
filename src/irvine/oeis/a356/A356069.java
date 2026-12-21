package irvine.oeis.a356;

import irvine.math.z.Z;
import irvine.oeis.HeinzWords;

/**
 * A356069 Number of divisors of n whose prime indices cover an interval of positive integers (A073491).
 * @author Gregory Morse
 */
public class A356069 extends HeinzWords {

  // For a fixed interval of indices, multiply the choices of positive exponents.
  static Z count(final int[] p, final boolean initial) {
    long total = 1;
    long ending = 0;
    for (int i = p.length - 1; i >= 0; ) {
      final int v = p[i];
      final int start = i;
      while (i >= 0 && p[i] == v) {
        --i;
      }
      if (start + 1 < p.length && v - p[start + 1] > 1) {
        ending = 0;
      }
      ending = (ending + (!initial || v == 1 ? 1 : 0)) * (start - i);
      total += ending;
    }
    return Z.valueOf(total);
  }

  /** Construct the sequence. */
  public A356069() {
    super(p -> count(p, false));
  }
}
