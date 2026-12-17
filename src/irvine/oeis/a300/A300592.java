package irvine.oeis.a300;

import irvine.math.z.Z;
import irvine.oeis.gf.DiagonalPowerSequence;

/**
 * A300592 E.g.f. A(x) satisfies: [x^n] A(x)^(n^2) = n^3 * [x^(n-1)] A(x)^(n^2) for n&gt;=1.
 * @author Gregory Morse
 */
public class A300592 extends DiagonalPowerSequence {

  /** Construct the sequence. */
  public A300592() {
    super(true, 1, n -> n.square(), n -> Z.ZERO, n -> n.pow(3));
  }
}
