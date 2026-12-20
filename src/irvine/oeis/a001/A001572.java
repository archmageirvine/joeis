package irvine.oeis.a001;

import irvine.math.z.Z;
import irvine.oeis.gf.IntegerGfSequence;

/**
 * A001572 Related to series-parallel networks.
 * @author Sean A. Irvine
 */
public class A001572 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A001572() {
    super(0, "1/(1+x*A000084(x))");
  }

  @Override
  public Z a(final long n) {
    return super.a(n).abs();
  }
}
