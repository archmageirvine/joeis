package irvine.oeis.a279;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A279540 a(0) = 0. For n &gt; 0, a(n) = 10^(a(n-1)).
 * @author Georg Fischer
 */
public class A279540 extends CachedSequence {

  /** Construct the sequence. */
  public A279540() {
    super(0, Long.class, (self, n) -> n == 0 ? Z.ZERO : Z.TEN.pow(self.a(n - 1)));
  }
}
