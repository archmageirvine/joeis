package irvine.oeis.a003;

import irvine.math.group.RealQuadraticClassNumber;
import irvine.math.z.Z;

/**
 * A003656 Discriminants of real quadratic fields with unique factorization.
 * @author Gregory Morse
 */
public class A003656 extends A003658 {

  private final boolean mNarrow;

  A003656(final boolean narrow) {
    mNarrow = narrow;
    super.next(); // Skip 1.
  }

  /** Construct the sequence. */
  public A003656() {
    this(false);
  }

  @Override
  public Z next() {
    while (true) {
      final Z d = super.next();
      if (RealQuadraticClassNumber.count(d.intValueExact(), mNarrow) == 1) {
        return d;
      }
    }
  }
}
