package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A402738 One-obstruction city-building sequence: a(n) is the least integer h &gt;= 0 for which exactly h indices i &lt; n have at most one j, i &lt; j &lt; n, with a(j) &gt; min(a(i), h).
 * @author Sean A. Irvine
 */
public class A402738 extends CachedSequence {

  private static final long[] SMALL = {0, 1, 2, 2, 2, 3};

  /** Construct the sequence. */
  public A402738() {
    super(1, Long.class, (self, n) -> {
      if (n <= 6) {
        return Z.valueOf(SMALL[(int) (n - 1)]);
      }
      final long q = (n - 7) / 9;
      switch ((int) ((n - 7) % 9)) {
        case 0:
          return self.a(4 * q + 3).add(2);
        case 3:
          return self.a(4 * q + 4).add(2);
        case 5:
          return self.a(4 * q + 5).add(2);
        case 8:
          return self.a(4 * q + 6).add(2);
        case 2:
        case 6:
          return Z.THREE;
        default:
          return Z.TWO;
      }
    });
  }
}
