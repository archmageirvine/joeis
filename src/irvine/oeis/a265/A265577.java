package irvine.oeis.a265;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a098.A098550;

/**
 * A265577 LCM-transform of Yellowstone permutation A098550.
 * @author Gregory Morse
 */
public class A265577 extends AbstractSequence {

  /** Construct the sequence. */
  public A265577() {
    super(1);
  }

  private final Sequence mA = new A098550();
  private Z mLcm = Z.ONE;
  @Override
  public Z next() {
    final Z term = mA.next();
    final Z ratio = term.divide(term.gcd(mLcm));
    mLcm = mLcm.multiply(ratio);
    return ratio;
  }
}
