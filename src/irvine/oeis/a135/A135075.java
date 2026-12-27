package irvine.oeis.a135;

import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A135075 A binomial recursion : a(n) = q(n) (see formula).
 * @author Gregory Morse
 */
public class A135075 extends CachedSequence {

  /** Construct the sequence. */
  public A135075() {
    super(1, Integer.class, (self, n) -> n == 1 ? Z.ZERO
      : Integers.SINGLETON.sum(1, n - 1, k -> Binomial.binomial(n, k).add(1).multiply(self.a(k))).add(1));
  }
}
