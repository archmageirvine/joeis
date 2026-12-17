package irvine.oeis.a300;

import irvine.math.z.Z;
import irvine.oeis.gf.DiagonalPowerSequence;

/**
 * A300596 E.g.f. A(x) satisfies: [x^n] A(x)^(n^4) = n^4 * [x^(n-1)] A(x)^(n^4) for n&gt;=1.
 * @author Gregory Morse
 */
public class A300596 extends DiagonalPowerSequence {

  /** Construct the sequence. */
  public A300596() {
    super(true, 1, n -> n.pow(4), n -> Z.ZERO, n -> n.pow(4));
  }
}
