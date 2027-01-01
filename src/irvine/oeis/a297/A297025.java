package irvine.oeis.a297;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.DirectSequence;
import irvine.oeis.a220.A220096;

/**
 * A297025 Number of iterations of A220096 required to reach 0 starting from n.
 * @author Gregory Morse
 */
public class A297025 extends AbstractSequence {

  private final DirectSequence mMap = DirectSequence.create(new A220096());
  private long mN = -1;

  /** Construct the sequence. */
  public A297025() {
    super(0);
  }

  @Override
  public Z next() {
    Z result = Z.ZERO;
    Z v = Z.valueOf(++mN);
    while (!v.isZero()) {
      v = mMap.a(v);
      result = result.add(1);
    }
    return result;
  }
}
