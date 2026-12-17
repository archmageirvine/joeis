package irvine.oeis.a326;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import junit.framework.TestCase;

/**
 * Check divisibility conditions by direct enumeration of small partitions.
 * @author Gregory Morse
 */
public class A326843Test extends TestCase {

  public void testSmall() {
    final Sequence[] seq = {new A326842(), new A326843(), new A326849(), new A326850(), new A326851(), new A326852()};
    for (int n = 0; n <= 20; ++n) {
      final int[] totals = new int[seq.length];
      if (n == 0) {
        totals[0] = 1;
        totals[1] = 1;
        totals[2] = 1;
        totals[4] = 1;
      } else {
        final IntegerPartition ip = new IntegerPartition(n);
        int[] p;
        while ((p = ip.next()) != null) {
          boolean divisors = true;
          boolean strict = true;
          for (int i = 0; i < p.length; ++i) {
            divisors &= n % p[i] == 0;
            strict &= i == 0 || p[i - 1] != p[i];
          }
          final boolean both = n % p.length == 0 && n % p[0] == 0;
          totals[0] += divisors && n % p.length == 0 ? 1 : 0;
          totals[1] += both ? 1 : 0;
          totals[2] += p.length * p[0] % n == 0 ? 1 : 0;
          totals[3] += strict && n % p[0] == 0 ? 1 : 0;
          totals[4] += strict && both ? 1 : 0;
          totals[5] += both && p[0] != p[p.length - 1] ? 1 : 0;
        }
      }
      for (int j = 0; j < totals.length; ++j) {
        assertEquals(Z.valueOf(totals[j]), seq[j].next());
      }
    }
  }
}
