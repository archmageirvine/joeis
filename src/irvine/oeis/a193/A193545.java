package irvine.oeis.a193;

import irvine.oeis.gf.LemniscaticMoments;

/**
 * A193545 E.g.f.: 2*L^2/(Pi^2*(1 + 2*Sum_{n&gt;=1} cosh(2*Pi*n*x/L)/cosh(n*Pi) )^2) where L = Lemniscate constant.
 * @author Gregory Morse
 */
public class A193545 extends LemniscaticMoments {

  /** Construct the sequence. */
  public A193545() {
    super(-2, false);
  }
}
