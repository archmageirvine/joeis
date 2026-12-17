package irvine.oeis.a403;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.DirectSequence;
import irvine.oeis.a402.A402498;

/**
 * A403239 Number of S_4-symmetric strictly distinct 4-dimensional vector partitions of (n, n, n, n).
 * @author Sean A. Irvine
 */
public class A403239 extends CachedSequence {

  private static final DirectSequence SEQ = DirectSequence.create(new A402498());

  /** Construct the sequence. */
  public A403239() {
    super(0, Long.class, (self, n) -> {
      if (n == 0) {
        return Z.ONE;
      }
      return SEQ.a(n).subtract(Integers.SINGLETON.sum(1, n / 2, k -> self.a(n - 2 * k).multiply(SEQ.a(k))));
    });
  }
}

