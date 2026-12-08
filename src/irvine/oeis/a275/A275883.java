package irvine.oeis.a275;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a269.A269526;

/**
 * A275883 Maximal element in n-th antidiagonal of A269526.
 * @author Gregory Morse
 */
public class A275883 extends AbstractSequence {

  /** Construct the sequence. */
  public A275883() {
    super(1);
  }

  private final Sequence mA = new A269526();
  private int mN = 0;
  @Override
  public Z next() {
    Z max = Z.ZERO;
    for (int k = ++mN; k > 0; --k) {
      max = max.max(mA.next());
    }
    return max;
  }
}
