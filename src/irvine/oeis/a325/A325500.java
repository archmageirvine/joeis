package irvine.oeis.a325;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a215.A215366;

/**
 * A325500 Heinz number of the set of Heinz numbers of integer partitions of n. Heinz numbers of rows of A215366.
 * @author Gregory Morse
 */
public class A325500 extends Sequence0 {

  private final A215366 mHeinz = new A215366();
  private int mN = -1;

  @Override
  public Z next() {
    Z product = Z.ONE;
    for (int k = Functions.PARTITIONS.z(++mN).intValueExact(); k > 0; --k) {
      product = product.multiply(Functions.PRIME.z(mHeinz.next()));
    }
    return product;
  }
}
