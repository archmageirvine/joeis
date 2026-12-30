package irvine.oeis.a122;

import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A122404 Number of preferential arrangements of n labeled elements where the exchange of elements among the levels is restricted to levels of different occupation numbers.
 * @author Gregory Morse
 */
public class A122404 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ZERO;
    }
    return IntegerPartition.iterate(mN, Z.ZERO, (sum, p) -> {
      Z count = Binomial.multinomial(mN, p);
      int kinds = 1;
      int run = 1;
      for (int i = 1; i < p.length; ++i) {
        if (p[i] == p[i - 1]) {
          count = count.divide(++run);
        } else {
          ++kinds;
          run = 1;
        }
      }
      return sum.add(count.multiply(Functions.FACTORIAL.z(kinds)));
    });
  }
}
