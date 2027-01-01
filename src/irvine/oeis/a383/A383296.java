package irvine.oeis.a383;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A383296 Primorial base echo numbers: primorial base expansion of k has the largest prime factor of k-1 as its suffix.
 * @author Gregory Morse
 */
public class A383296 extends FilterSequence {

  protected A383296(final boolean exact) {
    super(1, new A000027().skip(), n -> {
      Z k = n;
      Z q = Functions.GPF.z(n.subtract(1));
      for (int i = 1; !q.isZero(); ++i) {
        final long p = Functions.PRIME.l(i);
        if (exact ? q.mod(p) != k.mod(p) : q.mod(p) > k.mod(p)) {
          return false;
        }
        q = q.divide(p);
        k = k.divide(p);
      }
      return true;
    });
  }

  /** Construct the sequence. */
  public A383296() {
    this(true);
  }
}
