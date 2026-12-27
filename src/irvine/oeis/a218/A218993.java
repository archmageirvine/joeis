package irvine.oeis.a218;

import irvine.factor.factor.Jaguar;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.RationalLambdaSequence;

/**
 * A218993 Numerator of the least reduced fraction b/c &gt; 1 using divisors b and c of n.
 * @author Gregory Morse
 */
public class A218993 extends RationalLambdaSequence {

  /**
   * Return the least ratio greater than one between two divisors.
   * @param n number greater than one
   * @return the least ratio
   */
  public static Q leastRatio(final long n) {
    final Z[] d = Jaguar.factor(n).divisorsSorted();
    Q min = new Q(d[1]);
    for (int k = 2; k < d.length; ++k) {
      final Q r = new Q(d[k], d[k - 1]);
      if (r.compareTo(min) < 0) {
        min = r;
      }
    }
    return min;
  }

  protected A218993(final long part) {
    super(2, part, A218993::leastRatio);
  }

  /** Construct the sequence. */
  public A218993() {
    this(NUM);
  }
}
