package irvine.oeis.a061;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A061191 Numbers of the form (10*a + b)^2 + (10*b + a)^2 with a and b less than 10, in numerical order.
 * @author Georg Fischer
 */
public class A061191 extends FiniteSequence {

  private static TreeSet<Z> values() {
    final TreeSet<Z> res = new TreeSet<>();
    for (int a = 0; a <= 9; ++a) {
      for (int b = 0; b <= a; ++b) {
        final int x = 10 * a + b;
        final int y = 10 * b + a;
        res.add(Z.valueOf(x * x + y * y));
      }
    }
    return res;
  }

  /** Construct the sequence. */
  public A061191() {
    super(1, FINITE, values());
  }
}
