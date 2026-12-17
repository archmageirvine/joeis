package irvine.oeis.a351;

import irvine.math.z.Z;
import irvine.oeis.GreedySharedFactors;

/**
 * A351625 a(1) = 1, a(2) = 2; for n &gt; 2, a(n) is the smallest positive number that has not appeared that shares a factor with the largest previous term.
 * @author Gregory Morse
 */
public class A351625 extends GreedySharedFactors {

  private Z mMax = Z.TWO;

  /** Construct the sequence. */
  public A351625() {
    super(1, 2);
  }

  @Override
  protected Z[] targets(final Z x, final Z y) {
    mMax = mMax.max(y);
    return new Z[] {mMax};
  }
}
