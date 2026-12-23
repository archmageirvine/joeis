package irvine.oeis.a080;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a080.A080313;

/**
 * A080315 a(n) = A080313(n)/2.
 * @author Roman Anishchenko
 */
public class A080315 extends Sequence1 {

  private final A080313 mSeq = new A080313();

  /** Construct the sequence. */
  public A080315() {
    mSeq.next();
  }

  @Override
  public Z next() {
    return mSeq.next().divide2();
  }
}
