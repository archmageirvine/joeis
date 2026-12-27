package irvine.oeis.a193;

import irvine.oeis.gf.LemniscaticMoments;

/**
 * A193542 E.g.f.: 2*L^2/(Pi^2*(1 + 2*Sum_{n&gt;=1} cos(2*Pi*n*x/L)/cosh(n*Pi) )^2) where L = Lemniscate constant.
 * @author Gregory Morse
 */
public class A193542 extends LemniscaticMoments {

  /** Construct the sequence. */
  public A193542() {
    super(-2, true);
  }
}
