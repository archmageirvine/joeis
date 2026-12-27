package irvine.oeis.a067;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a062.A062361;

/**
 * A067162 a(n) = A062361(n)/n.
 * @author Gregory Morse
 */
public class A067162 extends AbstractSequence {

  private final Sequence mSeq = new A062361().skip();
  private long mN = 3;

  /** Construct the sequence. */
  public A067162() {
    super(4);
  }

  @Override
  public Z next() {
    return mSeq.next().divide(++mN);
  }
}
