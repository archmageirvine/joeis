package irvine.oeis.a357;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A357489 Numbers k such that the k-th composition in standard order is a triple (w,x,y) such that 2w = 3x + 4y.
 * @author Gregory Morse
 */
public class A357489 extends Sequence1 {
  private long mWeight = 0;
  private long mU = 1;

  @Override
  public Z next() {
    // Necessarily x=2u. At weight n the equation is n=5u+3y.
    while (mU > (mWeight - 3) / 5) {
      mWeight = Math.incrementExact(mWeight);
      mU = 1 + Math.floorMod(2 * (mWeight % 3) - 1, 3);
    }
    final long u = mU;
    mU += 3;
    final long y = (mWeight - 5 * u) / 3;
    // Increasing u decreases w, so these ranks increase at fixed weight.
    return Z.ONE.shiftLeft(mWeight - 1).add(Z.ONE.shiftLeft(2 * u + y - 1)).add(Z.ONE.shiftLeft(y - 1));
  }
}
