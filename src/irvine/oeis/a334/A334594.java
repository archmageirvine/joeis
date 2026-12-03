package irvine.oeis.a334;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A334594 Irregular table of binary interpretations of the rows of XOR triangles.
 * @author Gregory Morse
 */
public class A334594 extends Sequence1 {

  private Z mN = Z.ZERO;
  private XorTriangle mTriangle = new XorTriangle(Z.ZERO);

  @Override
  public Z next() {
    if (!mTriangle.hasNext()) {
      mN = mN.add(1);
      mTriangle = new XorTriangle(mN);
    }
    return mTriangle.next();
  }
}
