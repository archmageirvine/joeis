package irvine.oeis.a215;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a056.A056239;

/**
 * A215369 Numbers n with the same f-value as n+1, where f(n) = A056239(n) = Sum_{i} i*e_i for n = Product_{i} prime(i)^e_i.
 * @author Gregory Morse
 */
public class A215369 extends Sequence1 {

  private final A056239 mSeq = new A056239();
  private Z mLast = mSeq.next();
  private long mN = 0;

  @Override
  public Z next() {
    Z prev;
    do {
      ++mN;
      prev = mLast;
      mLast = mSeq.next();
    } while (!mLast.equals(prev));
    return Z.valueOf(mN);
  }
}
