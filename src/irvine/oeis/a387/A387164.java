package irvine.oeis.a387;

import java.util.function.Predicate;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a003.A003961;
import irvine.oeis.a228.A228058;

/**
 * A387164 Numbers k for which gcd(k, A003961(k)) = gcd(sigma(k), A003961(k)), and that satisfy Euler's condition for odd perfect numbers (A228058).
 * @author Gregory Morse
 */
public class A387164 extends FilterSequence {

  private static final A003961 SHIFT = new A003961();

  private static boolean accept(final Z n, final Predicate<Z> gcd) {
    final Z shifted = SHIFT.a(n);
    final Z g = n.gcd(shifted);
    return gcd.test(g) && g.equals(Functions.SIGMA1.z(n).gcd(shifted));
  }

  /**
   * Select by the common gcd.
   * @param gcd predicate on the common gcd
   */
  protected A387164(final Predicate<Z> gcd) {
    super(1, new A228058(), n -> accept(n, gcd));
  }

  /** Construct the sequence. */
  public A387164() {
    this(n -> true);
  }
}
