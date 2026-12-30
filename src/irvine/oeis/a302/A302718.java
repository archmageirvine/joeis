package irvine.oeis.a302;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A302718 Number of cycles in the n-Apollonian network.
 * @author Gregory Morse
 */
public class A302718 extends Sequence1 {

  // Howroyd's two boundary path counts and the total cycle count.
  private Z mC = Z.ZERO;
  private Z mD = Z.ZERO;
  private Z mCycles = Z.ONE;

  @Override
  public Z next() {
    final Z d2 = mD.square();
    final Z d3 = d2.multiply(mD);
    mCycles = mCycles.multiply(3).add(d3.multiply(16)).add(mC.multiply(9).add(51).multiply(d2))
      .add(mC.multiply(30).add(27).multiply(mD)).add(mC.square().multiply(3)).add(mC.multiply(9)).add(4);
    final Z c = d3.multiply2().add(d2.multiply(7)).add(mC.multiply(6).add(2).multiply(mD)).add(mC.multiply2());
    mD = d2.multiply(3).add(mD.multiply(5)).add(mC).add(1);
    mC = c;
    return mCycles;
  }
}
