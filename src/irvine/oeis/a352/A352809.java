package irvine.oeis.a352;

import irvine.math.z.Z;
import irvine.oeis.recur.GreedyDisjointBits;

/**
 * A352809 Lexicographically earliest sequence of distinct nonnegative integers such that for any proper divisor d of n the binary expansions of a(d) and a(n) have no common 1's.
 * @author Gregory Morse
 */
public class A352809 extends GreedyDisjointBits {

  /** Construct the sequence. */
  public A352809() {
    super(1, 0);
  }

  @Override
  protected Z forbidden(final int n) {
    Z mask = Z.ZERO;
    for (int d = 1; d <= n / d; ++d) {
      if (n % d == 0 && d < n) {
        mask = mask.or(term(d));
        if (d > 1) {
          mask = mask.or(term(n / d));
        }
      }
    }
    return mask;
  }
}
