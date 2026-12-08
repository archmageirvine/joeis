package irvine.oeis.a251;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a098.A098550;

/**
 * A251557 a(n) = 2 more than the largest even number among {A098550(1), A098550(2), ..., A098550(n)}.
 * @author Gregory Morse
 */
public class A251557 extends AbstractSequence {

  /** Construct the sequence. */
  public A251557() {
    super(1);
  }

  private final Sequence mA = new A098550();
  private Z mMax = Z.ZERO;
  @Override
  public Z next() {
    final Z term = mA.next();
    if (term.isEven()) {
      mMax = mMax.max(term);
    }
    return mMax.add(2);
  }
}
