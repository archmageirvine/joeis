package irvine.oeis.a052;

import irvine.math.function.Functions;
import irvine.math.group.RealQuadraticClassNumber;
import irvine.math.z.Z;
import irvine.oeis.a003.A003658;

/**
 * A052475 Discriminants of real quadratic number fields K with class number 2 such that the Hilbert class field of K is K(sqrt(5)).
 * @author Gregory Morse
 */
public class A052475 extends A003658 {

  private final int mDisc;

  A052475(final int disc) {
    mDisc = disc;
    super.next(); // Skip 1.
  }

  /** Construct the sequence. */
  public A052475() {
    this(5);
  }

  @Override
  public Z next() {
    // The biquadratic extension is unramified precisely when the two
    // positive fundamental discriminants multiply to the discriminant of K.
    while (true) {
      final int n = super.next().intValueExact();
      if (Functions.GCD.i(mDisc, n) == 1) {
        final int d = Math.multiplyExact(mDisc, n);
        if (RealQuadraticClassNumber.count(d, false) == 2) {
          return Z.valueOf(d);
        }
      }
    }
  }
}
