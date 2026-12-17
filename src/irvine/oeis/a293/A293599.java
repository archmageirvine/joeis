package irvine.oeis.a293;

import irvine.math.z.Z;
import irvine.oeis.gf.OddPowerLogarithm;

/**
 * A293599 The coefficient of x^(2^n+1)/(2^n+1) in the l.g.f. of A293598 for n&gt;=1.
 * @author Gregory Morse
 */
public class A293599 extends OddPowerLogarithm {

  private int mN = 0;

  /** Construct the sequence. */
  public A293599() {
    super(false, true);
  }

  @Override
  public Z next() {
    return coefficient(Z.ONE.shiftLeft(++mN).add(1));
  }
}
