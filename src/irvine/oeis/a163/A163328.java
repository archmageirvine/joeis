package irvine.oeis.a163;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a002.A002262;
import irvine.oeis.a025.A025581;
import irvine.oeis.a037.A037314;

/**
 * A163328 Square array A, where entry A(y,x) has the ternary digits of x interleaved with the ternary digits of y, converted back to decimal. Listed by antidiagonals: A(0,0), A(0,1), A(1,0), A(0,2), A(1,1), A(2,0), ...
 * @author Sean A. Irvine
 */
public class A163328 extends A025581 {

  private final DirectSequence mA = new A037314();
  private final Sequence mB = new A002262();

  @Override
  public Z next() {
    return mA.a(super.next()).add(mA.a(mB.next()).multiply(3));
  }
}
