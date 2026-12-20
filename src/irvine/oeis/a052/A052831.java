package irvine.oeis.a052;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.transform.CycleTransformSequence;
import irvine.oeis.transform.WeighTransformSequence;

/**
 * A052831 A simple grammar.
 * @author Sean A. Irvine
 */
public class A052831 extends Sequence0 {

  private final List<Z> mTerms = new ArrayList<>();
  private final Sequence mInput = new WeighTransformSequence(0, new LambdaSequence(0, n -> mTerms.get(n.intValue())));
  // The factor x shifts the transform, so only already computed terms are needed.
  private final Sequence mCycles = new CycleTransformSequence(0, mInput, 0, Z.ZERO);

  @Override
  public Z next() {
    final Z t = mCycles.next();
    mTerms.add(t);
    return t;
  }
}
