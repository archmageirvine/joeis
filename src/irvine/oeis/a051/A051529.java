package irvine.oeis.a051;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a000.A000081;
import irvine.oeis.transform.InvertTransform;

/**
 * A051529 INVERT transform of A000081 = [1, 1, 1, 2, 4, 9, 20, 48, 115, 286,...].
 * @author Sean A. Irvine
 */
public class A051529 extends Sequence0 {

  private final A000081 mTrees = new A000081();
  private final InvertTransform mTransform = new InvertTransform(0, new LambdaSequence(0, k -> k <= 1 ? Z.ONE : mTrees.a(k - 1)), 0);

  {
    mTransform.next();
  }

  @Override
  public Z next() {
    return mTransform.next();
  }
}
