package irvine.oeis.a159;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A159603 G.f.: A(x) = Sum_{n&gt;=0} log(1 + Sum_{k&gt;=1} k^n*x^k )^n/n!.
 * @author Gregory Morse
 */
public class A159603 extends Sequence0 {

  private int mN = -1;

  protected Z scale(final int n) {
    return Z.ONE;
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    final Z factor = scale(mN);
    // Group compositions by partition; the log expansion gives a falling factorial.
    return IntegerPartition.iterate(mN, Z.ZERO, (sum, p) -> {
      Z product = factor;
      for (final int k : p) {
        product = product.multiply(k);
      }
      return sum.add(IntegerPartition.multiplicity(p).multiply(Binomial.binomial(product, p.length)));
    });
  }
}
