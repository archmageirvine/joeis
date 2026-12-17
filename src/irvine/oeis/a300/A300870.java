package irvine.oeis.a300;

import irvine.math.z.Z;
import irvine.oeis.gf.DiagonalPowerSequence;

/**
 * A300870 E.g.f. A(x) satisfies: [x^n] A(x)^(n*(n+1)) = n*(n+1) * [x^(n-1)] A(x)^(n*(n+1)) for n&gt;=1.
 * @author Gregory Morse
 */
public class A300870 extends DiagonalPowerSequence {

  /** Construct the sequence. */
  public A300870() {
    super(true, 1, n -> n.multiply(n.add(1)), n -> Z.ZERO, n -> n.multiply(n.add(1)));
  }
}
