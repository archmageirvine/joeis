package irvine.oeis.a058;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;
import irvine.oeis.gf.IntegerGfSequence;

/**
 * A058088 McKay-Thompson series of class 8b for Monster.
 * @author Sean A. Irvine
 */
public class A058088 extends AbstractSequence {

  private final Sequence mSeries = new IntegerGfSequence(0, "(A010815(x^2)*A010815(x^4)/(A010815(x)*A010815(x^8)))^4+4*x*(A010815(x)*A010815(x^8)/(A010815(x^2)*A010815(x^4)))^4");
  protected int mN = -1;

  /** Construct the sequence. */
  public A058088() {
    super(0);
  }

  @Override
  public Z next() {
    ++mN;
    return mSeries.next();
  }
}
