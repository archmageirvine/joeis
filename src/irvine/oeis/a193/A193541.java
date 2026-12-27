package irvine.oeis.a193;

import irvine.oeis.gf.LemniscaticMoments;

/**
 * A193541 E.g.f.: sqrt(2)*L / (Pi*(1 + 2*Sum_{n&gt;=1} cos(2*Pi*n*x/L)/cosh(n*Pi) )) where L = Lemniscate constant.
 * @author Gregory Morse
 */
public class A193541 extends LemniscaticMoments {

  /** Construct the sequence. */
  public A193541() {
    super(-1, true);
  }
}
