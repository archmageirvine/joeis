package irvine.oeis.a013;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.transform.EgfExponentialTransform;

/**
 * A013520 A problem in derangements.
 * @author Sean A. Irvine
 */
public class A013520 extends Sequence0 {

  private static Z weight(final long n) {
    if (n <= 2) {
      return n == 1 ? Z.ZERO : Z.TWO;
    }
    final Z f = Functions.FACTORIAL.z(n - 1);
    Z sum = Z.ZERO;
    Z nn = Z.ONE;
    for (long k = 0; k < n; ++k, nn = nn.multiply(n)) {
      sum = sum.add(f.divide(Functions.FACTORIAL.z(k)).multiply(nn));
    }
    return sum.subtract(Z.valueOf(n - 1).pow(n - 1).multiply2());
  }

  private final Sequence mSeq = new EgfExponentialTransform(new LambdaSequence(1, A013520::weight)).skip();

  @Override
  public Z next() {
    return mSeq.next();
  }
}
