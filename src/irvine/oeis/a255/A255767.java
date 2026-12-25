package irvine.oeis.a255;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a116.A116608;

/**
 * A255767 Triangle read by rows: T(n,k) = sum of all parts of all partitions of n into k distinct parts.
 * @author Gregory Morse
 */
public class A255767 extends Sequence1 {

  /** Construct the sequence. */
  public A255767() {
    super();
  }

  private final A116608 mDistinct = new A116608();
  private int mN = 0;
  private int mK = 0;

  @Override
  public Z next() {
    if (++mK > (Functions.SQRT.i(8L * mN + 1) - 1) / 2) {
      ++mN;
      mK = 1;
    }
    return mDistinct.next().multiply(mN);
  }
}
