package irvine.oeis.a117;
// manually n2/n3add1 at 2026-12-08 

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.a078.A078783;

/**
 * A117072 Number at end of segment n of A078783.
 * @author Georg Fischer
 */
public class A117072 extends AbstractSequence {

  private A078783 mSeq = new A078783();

  /** Construct the sequence. */
  public A117072() {
    super(1);
    mSeq.next();
  }

  @Override
  public Z next() {
    mSeq.next();
    mSeq.next();
    return mSeq.next();
  }
}
