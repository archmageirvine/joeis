package irvine.oeis.a120;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence2;

/**
 * A120076 Numerators of row sums of rational triangle A120072/A120073.
 * @author Gregory Morse
 */
public class A120076 extends Sequence2 {

  private long mN = 1;
  private Q mSum = Q.ONE;

  protected Q nextQ() {
    mSum = mSum.add(new Q(Z.ONE, Z.valueOf(++mN).square()));
    return mSum.subtract(new Q(1, mN));
  }

  @Override
  public Z next() {
    return nextQ().num();
  }
}
