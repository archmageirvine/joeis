package irvine.oeis.a172;

import irvine.math.z.Z;
import irvine.oeis.gf.DiagonalPowerSequence;

/**
 * A172440 G.f. satisfies: [x^n] A(x)^((n+1)^2) = (n+1)^2 for n&gt;=1; that is, the coefficient of x^n in the (n+1)^2 power of g.f. A(x) equals (n+1)^2.
 * @author Gregory Morse
 */
public class A172440 extends DiagonalPowerSequence {

  /** Construct the sequence. */
  public A172440() {
    super(false, 1, n -> n.add(1).square(), n -> n.add(1).square(), n -> Z.ZERO);
  }
}
