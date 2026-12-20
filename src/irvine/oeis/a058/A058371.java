package irvine.oeis.a058;

import irvine.math.z.Z;
import irvine.oeis.transform.EulerTransform;

/**
 * A058371 The sequence S defined in A058540.
 * @author Sean A. Irvine
 */
public class A058371 extends EulerTransform {

  /** Construct the sequence. */
  public A058371() {
    super(0, 0);
  }

  @Override
  protected Z advance() {
    return mN == 1 ? Z.ONE : Z.ZERO;
  }

  @Override
  public Z next() {
    // S counts multisets of at least two objects drawn from x + 2*S.
    // First omit the unknown singleton of weight n, then restore it in
    // the Euler input, its logarithmic derivative and the full transform.
    final Z t = super.next();
    if (mN < 2) {
      return Z.ZERO;
    }
    final Z singletons = t.multiply2();
    mAs.set(mN, singletons);
    mCs.set(mN, mCs.get(mN).add(singletons.multiply(mN)));
    mBs.set(mN, t.add(singletons));
    return t;
  }
}
