package irvine.oeis.a403;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a002.A002808;

/**
 * A403313 Composite numbers k such that k divides (Sum_{p prime, p|k} (k/p)^2) - 1.
 * @author Sean A. Irvine
 */
public class A403313 extends FilterSequence {

  /** Construct the sequence. */
  public A403313() {
    super(1, new A002808(), c -> {
      Z sum = Z.ZERO;
      for (final Z p : Jaguar.factor(c).toZArray()) {
        sum = sum.add(c.divide(p).square());
      }
      return sum.mod(c).isOne();
    });
  }
}
