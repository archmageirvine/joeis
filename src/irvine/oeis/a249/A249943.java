package irvine.oeis.a249;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a098.A098551;

/**
 * A249943 a(n) = smallest k such that the numbers 1..n appear among A098550(1), ..., A098550(k), or a(n) = 0 if there is no such k.
 * there is no such k.
 * @author Gregory Morse
 */
public class A249943 extends AbstractSequence {

  /** Construct the sequence. */
  public A249943() {
    super(1);
  }

  private final Sequence mA = new A098551();
  private Z mT = Z.ZERO;
  @Override
  public Z next() {
    mT = mT.max(mA.next());
    return mT;
  }
}
