package irvine.oeis.a400;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.DirectSequence;
import irvine.oeis.a401.A401442;

/**
 * A087707.a(n) = Sum_{k=0..floor((n-1)/2)} A401442(k+1)*a(n-2*k-1), where a(0) = 1.
 * @author Sean A. Irvine
 */
public class A400060 extends CachedSequence {

  private static final DirectSequence SEQ = DirectSequence.create(new A401442());

  /** Construct the sequence. */
  public A400060() {
    super(1, Long.class, (self, n) -> {
      if (n == 0) {
        return Z.ONE;
      }
      return Integers.SINGLETON.sum(0, (n - 1) / 2, k -> SEQ.a(k + 1).multiply(self.a(n - 2 * k - 1)));
    });
  }
}
