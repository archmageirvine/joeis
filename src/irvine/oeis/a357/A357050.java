package irvine.oeis.a357;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.a005.A005101;

/**
 * A357050 Number of ways A005101(n)+1 can be written as sum of a subset of the proper divisors of A005101(n), the n-th abundant number.
 * @author Gregory Morse
 */
public class A357050 extends A005101 {

  @Override
  public Z next() {
    final Z n = super.next();
    final int target = n.intValueExact() + 1;
    final Z[] counts = new Z[target + 1];
    Arrays.fill(counts, Z.ZERO);
    counts[0] = Z.ONE;
    for (final Z d : Jaguar.factor(n).divisors()) {
      if (!d.equals(n)) {
        final int part = d.intValueExact();
        for (int j = target; j >= part; --j) {
          counts[j] = counts[j].add(counts[j - part]);
        }
      }
    }
    return counts[target];
  }
}
