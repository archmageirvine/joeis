package irvine.oeis.a004;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;
import irvine.oeis.gf.IntegerGfSequence;

/**
 * A004025 Theta series of b.c.c. lattice with respect to long edge.
 * @author Sean A. Irvine
 */
public class A004025 extends AbstractSequence {

  private final Sequence mSeries = new IntegerGfSequence(0, "2*A010815(x^2)^5*A010815(x^8)^4/(A010815(x)^2*A010815(x^4)^4)");

  /** Construct the sequence. */
  public A004025() {
    super(1);
  }

  @Override
  public Z next() {
    return mSeries.next();
  }
}
