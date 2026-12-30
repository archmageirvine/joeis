package irvine.oeis.a090;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000796;

/**
 * A090897 Next n digits of Pi.
 * @author Gregory Morse
 */
public class A090897 extends Sequence1 {

  private final Sequence mDigits;
  private int mN = 0;

  protected A090897(final Sequence digits) {
    mDigits = digits;
  }

  /** Construct the sequence. */
  public A090897() {
    this(new A000796());
  }

  @Override
  public Z next() {
    ++mN;
    Z t = Z.ZERO;
    for (int k = 0; k < mN; ++k) {
      t = t.multiply(10).add(mDigits.next());
    }
    return t;
  }
}
