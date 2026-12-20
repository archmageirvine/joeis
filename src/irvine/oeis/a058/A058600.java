package irvine.oeis.a058;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;
import irvine.oeis.gf.IntegerGfSequence;

/**
 * A058600 McKay-Thompson series of class 27a for Monster.
 * @author Sean A. Irvine
 */
public class A058600 extends AbstractSequence {

  private final Sequence mSeries = new IntegerGfSequence(0, "A010815(x^3)/A010815(x^27)+3*x^2*A010815(x^27)/A010815(x^3)");

  /** Construct the sequence. */
  public A058600() {
    super(-1);
  }

  @Override
  public Z next() {
    return mSeries.next();
  }
}
