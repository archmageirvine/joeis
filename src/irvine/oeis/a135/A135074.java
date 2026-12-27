package irvine.oeis.a135;

import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A135074 A binomial recursion: a(n) is the coefficient of x in z(n), where z(1) = x and z(n) = 1 + Sum_{k=1..n-1} (binomial(n,k) + 1)*z(k) for n &gt; 1.
 * @author Gregory Morse
 */
public class A135074 extends CachedSequence {

  /** Construct the sequence. */
  public A135074() {
    super(1, Integer.class, (self, n) -> n == 1 ? Z.ONE
      : Integers.SINGLETON.sum(1, n - 1, k -> Binomial.binomial(n, k).add(1).multiply(self.a(k))));
  }
}
