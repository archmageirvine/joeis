package irvine.oeis.a330;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A330420 Running totals in A330401.
 * @author Gregory Morse
 */
public class A330420 extends Sequence0 {

  private final A330401 mSeq;
  private boolean mFirst = true;

  protected A330420(final A330401 seq) {
    mSeq = seq;
  }

  /** Construct the sequence. */
  public A330420() {
    this(new A330401());
  }

  @Override
  public Z next() {
    if (mFirst) {
      mFirst = false;
      return Z.ZERO;
    }
    mSeq.next();
    return Z.valueOf(mSeq.total());
  }
}
