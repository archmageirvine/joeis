package irvine.oeis.a111;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.a109.A109626;

/**
 * A111626 T(2n, n)/n of A109626.
 * @author Gregory Morse
 */
public class A111626 extends AbstractSequence {

  /** Construct the sequence. */
  public A111626() {
    super(1);
  }

  private final A109626 mA = new A109626();
  private int mN = 0;
  @Override
  public Z next() {
    final int n = ++mN;
    return mA.matrixElement(2 * n, n).divide(n);
  }
}
