package irvine.oeis.a336;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.RestrictedFactorizationSequence;
import irvine.oeis.a000.A000027;

/**
 * A336496 Products of superfactorials (A000178).
 * @author Gregory Morse
 */
public class A336496 extends FilterSequence {

  private static boolean isSuperfactorial(final Z n) {
    int k = 2;
    Z f;
    do {
      f = Functions.SUPERFACTORIAL.z(k++);
    } while (f.compareTo(n) < 0);
    return f.equals(n);
  }

  private A336496(final RestrictedFactorizationSequence counts) {
    super(1, new A000027(), v -> !counts.a(v).isZero());
  }

  /** Construct the sequence. */
  public A336496() {
    this(new RestrictedFactorizationSequence(A336496::isSuperfactorial, false));
  }
}
