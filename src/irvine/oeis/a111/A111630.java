package irvine.oeis.a111;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.a109.A109626;

/**
 * A111630 T(3n, 3n-2)/n of A109626.
 * @author Gregory Morse
 */
public class A111630 extends AbstractSequence {

  /** Construct the sequence. */
  public A111630() {
    super(1);
  }

  private final A109626 mA = new A109626();
  private int mN = 0;
  @Override
  public Z next() {
    final int n = ++mN;
    return mA.matrixElement(3 * n, 3 * n - 2).divide(n);
  }
}
