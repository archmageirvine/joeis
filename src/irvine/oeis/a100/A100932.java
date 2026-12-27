package irvine.oeis.a100;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A100932 Number of partitions of n such that multiplicities of parts are divisors of n.
 * @author Gregory Morse
 */
public class A100932 extends Sequence1 {

  private int mN;

  @Override
  public Z next() {
    final Z[] p = new Z[++mN + 1];
    Arrays.fill(p, Z.ZERO);
    p[0] = Z.ONE;
    final Z[] divisors = Jaguar.factor(mN).divisorsSorted();
    for (int k = 1; k <= mN; ++k) {
      for (int i = mN; i >= k; --i) {
        for (final Z d : divisors) {
          if (d.intValue() > i / k) {
            break;
          }
          p[i] = p[i].add(p[i - k * d.intValue()]);
        }
      }
    }
    return p[mN];
  }
}
