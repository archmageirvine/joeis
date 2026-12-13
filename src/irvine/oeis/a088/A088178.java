package irvine.oeis.a088;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A088178 Sequence of distinct products b(n)*b(n+1), n=1,2,3,..., of the terms b(n) of A088177.
 * @author Gregory Morse
 */
public class A088178 extends Sequence1 {

  private final A088177 mSeq = new A088177();
  private Z mPrevious = mSeq.next();

  @Override
  public Z next() {
    final Z next = mSeq.next();
    final Z product = mPrevious.multiply(next);
    mPrevious = next;
    return product;
  }
}
