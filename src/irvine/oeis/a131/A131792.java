package irvine.oeis.a131;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A131792 Main diagonal of triangle A131791: a(n) = A131791(n,n) for n&gt;=0.
 * @author Gregory Morse
 */
public class A131792 extends Sequence0 {

  private final boolean mGeometric;
  private int mN = -1;

  protected A131792(final boolean geometric) {
    mGeometric = geometric;
  }

  /** Construct the sequence. */
  public A131792() {
    this(false);
  }

  @Override
  public Z next() {
    ++mN;
    Z[] row = {Z.ONE};
    for (int k = 1; k <= mN; ++k) {
      row = A131791.extend(row, k, mGeometric, mN + 1);
    }
    return row[mN];
  }
}
