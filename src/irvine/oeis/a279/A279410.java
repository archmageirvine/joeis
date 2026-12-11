package irvine.oeis.a279;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A279410 Numbers whose squares have identical middle digits in base 10.
 * @author Gregory Morse
 */
public class A279410 extends FilterSequence {

  /** Construct the sequence. */
  public A279410() {
    super(1, new A000027(), A279410::hasEqualMiddleDigits);
  }

  private static boolean hasEqualMiddleDigits(final Z n) {
    final String s = n.square().toString();
    final int mid = s.length() / 2;
    return (s.length() & 1) == 0 && s.charAt(mid - 1) == s.charAt(mid);
  }
}
