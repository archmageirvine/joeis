package irvine.oeis.a343;

import irvine.math.z.Z;

/**
 * A343473 G.f.: 1 + (1*x)/(1 + (2*x)^2/(1 + (3*x)^3/(1 + (4*x)^4/(1 + (5*x)^5/(1 + ...))))).
 * @author Gregory Morse
 */
public class A343473 extends A343468 {

  /** Construct the sequence. */
  public A343473() {
    super(k -> Z.valueOf(k).pow(k));
  }
}
