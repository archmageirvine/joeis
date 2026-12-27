package irvine.oeis.a304;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.a001.A001037;
import irvine.oeis.a027.A027376;
import irvine.oeis.a303.A303117;

/**
 * A304200 a(n) is the number of cyclic permutations with at most 2 ascents.
 * @author Gregory Morse
 */
public class A304200 extends A303117 {

  private final DirectSequence mTernary = DirectSequence.create(new A027376());
  private final A001037 mBinary = new A001037();

  /** Construct the sequence. */
  public A304200() {
    super();
  }

  @Override
  public Z next() {
    final Z count = super.next();
    if (mN > 2 && (mN & 3) == 2) {
      return count.add(mTernary.a(mN / 2)).subtract(mBinary.a(mN / 2).multiply(mN));
    }
    return count;
  }
}
