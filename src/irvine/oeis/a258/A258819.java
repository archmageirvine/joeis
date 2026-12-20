package irvine.oeis.a258;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a014.A014682;

/**
 * A258819 Least number k such that A258769(k) = n.
 * @author Georg Fischer
 */
public class A258819 extends LambdaSequence {

  private static final A014682 STEP = new A014682();

  private static long matches(final long k) {
    Z t = Z.valueOf(k);
    long count = 0;
    long pos = 0;
    while (true) {
      if (t.equals(Z.valueOf(++pos))) {
        ++count;
      }
      if (t.isOne()) {
        return count;
      }
      t = STEP.a(t);
    }
  }

  /** Construct the sequence. */
  public A258819() {
    super(0, n -> {
      long k = 1;
      while (matches(k) != n) {
        ++k;
      }
      return Z.valueOf(k);
    });
  }
}
