package irvine.oeis.a325;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a048.A048250;
import irvine.oeis.a228.A228058;

/**
 * A325376 Terms k of A228058 such that gcd(k - A048250(k), A162296(k) - k) = A162296(k) - k.
 * @author Gregory Morse
 */
public class A325376 extends FilterSequence {

  private static final A048250 SQUAREFREE_SUM = new A048250();

  private static boolean divides(final Z n) {
    final Z sum = SQUAREFREE_SUM.a(n);
    final Z a = n.subtract(sum);
    final Z b = Functions.ALIQUOT.z(n).subtract(sum);
    return a.gcd(b).equals(b);
  }

  /** Construct the sequence. */
  public A325376() {
    super(1, new A228058(), A325376::divides);
  }
}
