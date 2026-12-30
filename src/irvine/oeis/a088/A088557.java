package irvine.oeis.a088;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A088557 Least even leg of primitive Pythagorean triangles with odd leg 2n+1.
 * @author Gregory Morse
 */
public class A088557 extends Sequence1 {

  private long mN = 0;
  private final boolean mOdd;

  protected A088557(final boolean odd) {
    mOdd = odd;
  }

  /** Construct the sequence. */
  public A088557() {
    this(true);
  }

  @Override
  public Z next() {
    // Use the closest coprime factor pair of the odd leg or half the even leg.
    final Z n = Z.valueOf(2 * ++mN + (mOdd ? 1 : 0));
    Z best = Z.ONE;
    for (final Z d : Jaguar.factor(n).divisorsSorted()) {
      if (d.square().compareTo(n) > 0) {
        break;
      }
      if (d.gcd(n.divide(d)).isOne()) {
        best = d;
      }
    }
    final Z diff = n.divide(best).square().subtract(best.square());
    return mOdd ? diff.divide2() : diff;
  }
}
