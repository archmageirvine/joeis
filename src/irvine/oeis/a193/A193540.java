package irvine.oeis.a193;

import irvine.oeis.gf.LemniscaticMoments;

/**
 * A193540 E.g.f.: Pi/(sqrt(2)*L) * (1 + 2*Sum_{n&gt;=1} cos(2*Pi*n*x/L)/cosh(n*Pi)) where L = Lemniscate constant.
 * @author Gregory Morse
 */
public class A193540 extends LemniscaticMoments {

  /** Construct the sequence. */
  public A193540() {
    super(1, true);
  }
}
