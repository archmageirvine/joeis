package irvine.oeis.a218;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a213.A213730;

/**
 * A218618 Absolute value of a(n) tells the size of the n-th side-tree ("tendril", A213730(n)) in the binary beanstalk; the sign tells on which side of the infinite trunk (A179016) it is.
 * @author Gregory Morse
 */
public class A218618 extends Sequence0 {

  private final Sequence mRoots = new A213730();
  private final Sequence mSizes = new A218786();

  @Override
  public Z next() {
    final Z root = mRoots.next();
    if (root.isZero()) {
      return Z.ZERO;
    }
    final Z nodes = mSizes.next().multiply2().add(1);
    return root.isEven() ? nodes : nodes.negate();
  }
}
