package irvine.oeis.a229;

import irvine.math.z.Z;
import irvine.oeis.gf.DiagonalPowerSequence;

/**
 * A229041 G.f. A(x) satisfies: [x^n] A(x)^(n^2-n+1) = 0 for n&gt;=2.
 * @author Gregory Morse
 */
public class A229041 extends DiagonalPowerSequence {

  /** Construct the sequence. */
  public A229041() {
    super(false, 1, n -> n.square().subtract(n).add(1), n -> Z.ZERO, n -> Z.ZERO);
  }
}
