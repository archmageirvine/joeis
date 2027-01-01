package irvine.oeis.a134;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;

/**
 * A134476 a(n) = numerator of Product_{j=1..n} 1/(1 + 1/A134473(j)).
 * @author Gregory Morse
 */
public class A134476 extends Sequence1 {

  private final Sequence mSeq = new A134473();
  protected Q mProduct = Q.ONE;

  @Override
  public Z next() {
    final Z k = mSeq.next();
    mProduct = mProduct.multiply(k).divide(k.add(1));
    return mProduct.num();
  }
}
