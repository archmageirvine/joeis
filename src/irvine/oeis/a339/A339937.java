package irvine.oeis.a339;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A339937 Numbers k such that k and k+1 are both coreful abundant numbers (A308053).
 * @author Gregory Morse
 */
public class A339937 extends Sequence1 {

  private final A339936 mOdd = new A339936();
  private Z mPending = null;

  private boolean abundant(final Z n) {
    return Predicates.ABUNDANT.is(n.divide(Functions.RAD.z(n)));
  }

  @Override
  public Z next() {
    while (true) {
      // Each pair has exactly one odd member; test both neighbors in order.
      if (mPending != null) {
        final Z odd = mPending;
        mPending = null;
        if (abundant(odd.add(1))) {
          return odd;
        }
      }
      mPending = mOdd.next();
      final Z even = mPending.subtract(1);
      if (abundant(even)) {
        return even;
      }
    }
  }
}
