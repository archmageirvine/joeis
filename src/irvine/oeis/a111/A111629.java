package irvine.oeis.a111;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.a109.A109626;

/**
 * A111629 a(n) = A109626(3n, n)/n.
 * @author Gregory Morse
 */
public class A111629 extends AbstractSequence {

  /** Construct the sequence. */
  public A111629() {
    super(1);
  }

  private final A109626 mA = new A109626();
  private int mN = 0;
  @Override
  public Z next() {
    final int n = ++mN;
    return mA.matrixElement(3 * n, n).divide(n);
  }
}
