package irvine.oeis.a260;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A260820 Nonnegative integers n such that n^3-3 is divisible by n-3.
 * @author Georg Fischer
 */
public class A260820 extends FiniteSequence {

  private static TreeSet<Z> values() {
    final TreeSet<Z> res = new TreeSet<>();
    // n - 3 must divide 3^3 - 3.
    for (int n = 0; n <= 3 + 24; ++n) {
      if (n != 3 && 24 % (n - 3) == 0) {
        res.add(Z.valueOf(n));
      }
    }
    return res;
  }

  /** Construct the sequence. */
  public A260820() {
    super(1, FINITE, values());
  }
}
