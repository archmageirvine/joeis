package irvine.oeis.a290;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a210.A210252;

/**
 * A290326 Triangle read by rows: T(n,k) is the number of c-nets with n+1 faces and k+1 vertices.
 * @author Gregory Morse
 */
public class A290326 extends Sequence1 {

  private int mN = 1;
  private int mK = 0;

  @Override
  public Z next() {
    if (++mK > (mN < 3 ? mN : 2 * mN - 3)) {
      ++mN;
      mK = 1;
    }
    // Duality exchanges vertices and faces.
    return A210252.qStar(Math.min(mN, mK), Math.max(mN, mK));
  }
}
