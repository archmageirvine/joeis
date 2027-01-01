package irvine.oeis.a143;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000005;

/**
 * A143615 Triangle A054521 * A000005 as a vector.
 * @author Gregory Morse
 */
public class A143615 extends Sequence1 {

  private final DirectSequence mA;
  private int mN = 0;

  protected A143615(final DirectSequence values) {
    mA = values;
  }

  /** Construct the sequence. */
  public A143615() {
    this(new A000005());
  }

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (int k = 1; k <= mN; ++k) {
      if (Functions.GCD.i(k, mN) == 1) {
        sum = sum.add(mA.a(k));
      }
    }
    return sum;
  }
}
