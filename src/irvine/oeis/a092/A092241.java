package irvine.oeis.a092;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a027.A027907;

/**
 * A092241 Triangle read by rows: row n gives coefficients of (1+x+x^2)^n mod n.
 * @author Gregory Morse
 */
public class A092241 extends Sequence0 {

  private final A027907 mTrinomial = new A027907();
  private long mN = 0;
  private long mK = -1;

  @Override
  public Z next() {
    if (++mK > 2 * mN) {
      ++mN;
      mK = 0;
    }
    final Z t = mTrinomial.next();
    return mN == 0 ? Z.ZERO : Z.valueOf(t.mod(mN));
  }
}
