package irvine.oeis.a386;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A386688 Squares in A386687.
 * @author Gregory Morse
 */
public class A386688 extends Sequence1 {

  private Z mRoot = Z.ZERO;
  private Z mIndex = Z.ZERO;

  @Override
  public Z next() {
    if (mIndex.isZero()) {
      mIndex = Z.ONE;
      return Z.ZERO;
    }
    // The sum grows by mIndex until the next square. For an increment x
    // of the root, split mIndex = d*e with d | x and e | (2*mRoot+x).
    Z step = mIndex;
    final Z twice = mRoot.multiply2();
    for (final Z d : Jaguar.factor(mIndex).divisors()) {
      final Z e = mIndex.divide(d);
      final Z g = d.gcd(e);
      if (twice.mod(g).isZero()) {
        final Z mod = e.divide(g);
        if (!mod.isOne()) {
          final Z t = twice.divide(g).negate().multiply(d.divide(g).modInverse(mod)).mod(mod);
          step = step.min(d.multiply(t.isZero() ? mod : t));
        } else {
          step = step.min(d);
        }
      }
    }
    mIndex = mIndex.add(step.multiply(twice.add(step)).divide(mIndex));
    mRoot = mRoot.add(step);
    return mRoot.square();
  }
}
