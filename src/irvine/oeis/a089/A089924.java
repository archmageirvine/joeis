package irvine.oeis.a089;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000219;
import irvine.oeis.transform.EulerTransform;

/**
 * A089924 Number of plane partitions of n with 3 or more columns.
 * @author Gregory Morse
 */
public class A089924 extends Sequence1 {
  private final Sequence mAll = new A000219();
  private final Sequence mBounded = new EulerTransform(1, new LambdaSequence(1, n -> Z.valueOf(Math.min(n, 2))));

  /** Construct the sequence. */
  public A089924() {
    mAll.next();
  }

  @Override
  public Z next() {
    return mAll.next().subtract(mBounded.next());
  }
}
