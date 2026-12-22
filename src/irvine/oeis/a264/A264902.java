package irvine.oeis.a264;

import irvine.math.z.Z;
import irvine.oeis.DefectiveParkingFunctions;
import irvine.oeis.Sequence0;

/**
 * A264902 Number T(n,k) of defective parking functions of length n and defect k; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=max(0,n-1), read by rows.
 * @author Gregory Morse
 */
public class A264902 extends Sequence0 {

  /** Construct the sequence. */
  public A264902() {
    super();
  }

  private int mN = 0;
  private int mK = 0;

  @Override
  public Z next() {
    final Z term = DefectiveParkingFunctions.count(mN, mK);
    if (++mK >= mN) {
      ++mN;
      mK = 0;
    }
    return term;
  }
}
