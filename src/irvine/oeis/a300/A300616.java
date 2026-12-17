package irvine.oeis.a300;

import irvine.math.z.Z;
import irvine.oeis.gf.DiagonalPowerSequence;

/**
 * A300616 E.g.f. A(x) satisfies: [x^n] A(x)^n = n^2 * [x^(n-1)] A(x)^n for n&gt;=1.
 * @author Gregory Morse
 */
public class A300616 extends DiagonalPowerSequence {

  /** Construct the sequence. */
  public A300616() {
    super(true, 1, n -> n, n -> Z.ZERO, n -> n.square());
  }
}
