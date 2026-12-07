package irvine.oeis.a347;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a342.A342585;

/**
 * A347315 a(n) = sum of row beginning with n when inventory sequence A342585 is written as an irregular triangle.
 * @author Gregory Morse
 */
public class A347315 extends AbstractSequence {

  /** Construct the sequence. */
  public A347315() {
    super(0);
  }

  private final Sequence mA = new A342585();
  @Override
  public Z next() {
    Z sum = Z.ZERO;
    Z t;
    while (!(t = mA.next()).isZero()) {
      sum = sum.add(t);
    }
    return sum;
  }
}
