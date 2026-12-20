package irvine.oeis.a052;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.Sequence;
import irvine.oeis.transform.EulerTransform;
import irvine.oeis.transform.WeighTransformSequence;

/**
 * A052869 A simple grammar.
 * @author Sean A. Irvine
 */
public class A052869 extends EulerTransform {

  private final Sequence mWeigh = new WeighTransformSequence(0, new LambdaSequence(0, n -> mBs.get(n.intValue())));

  /** Construct the sequence. */
  public A052869() {
    super(0, 0);
  }

  @Override
  protected Z advance() {
    return mWeigh.next();
  }
}
