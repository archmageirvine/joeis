package irvine.oeis.a250;

import irvine.math.z.Z;
import irvine.oeis.gf.DiagonalPowerSequence;

/**
 * A250117 G.f. A(x) satisfies: [x^n] A(x)^((n+1)(n+2)/2) = 0 for n&gt;1 with a(0)=1 and a(1)=2.
 * @author Gregory Morse
 */
public class A250117 extends DiagonalPowerSequence {

  /** Construct the sequence. */
  public A250117() {
    super(false, 2, n -> n.add(1).multiply(n.add(2)).divide2(), n -> Z.ZERO, n -> Z.ZERO);
  }
}
