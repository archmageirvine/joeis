package irvine.oeis.a102;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A102190 Irregular triangle read by rows: coefficients of cycle index polynomial for the cyclic group C_n, Z(C_n,x), multiplied by n.
 * @author Gregory Morse
 */
public class A102190 extends Sequence1 {

  private int mN = 0;
  private int mK = 0;
  private Z[] mDivisors = new Z[0];

  /** Construct the sequence. */
  public A102190() {
    super();
  }

  @Override
  public Z next() {
    if (mK == mDivisors.length) {
      mDivisors = Jaguar.factor(++mN).divisorsSorted();
      mK = 0;
    }
    return Functions.PHI.z(mDivisors[mK++]);
  }
}
