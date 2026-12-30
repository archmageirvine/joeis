package irvine.oeis.a322;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A322527 Number of integer partitions of n whose product of parts is a power of a squarefree number (A072774).
 * @author Gregory Morse
 */
public class A322527 extends Sequence0 {

  private int mN = -1;

  private boolean is(final Z n) {
    final FactorSequence fs = Jaguar.factor(n);
    return n.equals(Z.ONE) || fs.maxExponent() == fs.minExponent();
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    final IntegerPartition part = new IntegerPartition(mN);
    int[] p;
    long count = 0;
    while ((p = part.next()) != null) {
      Z product = Z.ONE;
      for (final int k : p) {
        product = product.multiply(k);
      }
      if (is(product)) {
        ++count;
      }
    }
    return Z.valueOf(count);
  }
}
