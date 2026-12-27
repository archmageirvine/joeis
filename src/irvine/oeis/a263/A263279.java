package irvine.oeis.a263;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a259.A259934;

/**
 * A263279 a(n) = A263259(A259934(n)); one-based position of A259934(n) at row n of table A263265.
 * @author Gregory Morse
 */
public class A263279 extends Sequence0 {

  private final DirectSequence mSource = DirectSequence.create(0, new A263259());
  private final A259934 mIndex = new A259934();

  @Override
  public Z next() {
    return mSource.a(mIndex.next().intValueExact());
  }
}
