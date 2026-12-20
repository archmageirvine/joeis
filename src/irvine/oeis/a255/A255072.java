package irvine.oeis.a255;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.a005.A005811;

/**
 * A255072 Number of steps to reach 0 starting with n and using the iterated process: x -&gt; x - (number of runs in binary representation of x).
 * @author Gregory Morse
 */
public class A255072 extends CachedSequence {

  private final A005811 mRuns = new A005811();

  /** Construct the sequence. */
  public A255072() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    return n == 0 ? Z.ZERO : a(n - mRuns.a(n).intValueExact()).add(1);
  }
}
