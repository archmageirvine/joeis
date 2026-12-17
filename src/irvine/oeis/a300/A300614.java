package irvine.oeis.a300;

import irvine.math.z.Z;
import irvine.oeis.gf.DiagonalPowerSequence;

/**
 * A300614 E.g.f. A(x) satisfies: [x^n] A(x)^(n^5) = n^5 * [x^(n-1)] A(x)^(n^5) for n&gt;=1.
 * @author Gregory Morse
 */
public class A300614 extends DiagonalPowerSequence {

  /** Construct the sequence. */
  public A300614() {
    super(true, 1, n -> n.pow(5), n -> Z.ZERO, n -> n.pow(5));
  }
}
