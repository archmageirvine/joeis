package irvine.oeis.a064;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A064002 List pairs (i,j) with 1 &lt;= i &lt;= j in colexicographic order: (1,1), (1,2), (2,2), (1,3), (2,3), (3,3), (1,4), ... Let a(1) = 1. Then for n&gt;=2 if the (n-1)-st pair is (i,j) then a(n) = a(i) + a(j) + 1.
 * @author Sean A. Irvine
 */
public class A064002 extends CachedSequence {

  /** Construct the sequence. */
  public A064002() {
    super(1, Integer.class, (self, n) -> {
      if (n == 1) {
        return Z.ONE;
      }
      final int j = (int) ((1 + Math.sqrt(8L * (n - 2) + 1)) / 2);
      final int i = (int) (n - 1 - (long) j * (j - 1) / 2);
      return self.a(i).add(self.a(j)).add(1);
    });
  }
}
