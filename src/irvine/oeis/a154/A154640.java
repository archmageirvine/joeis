package irvine.oeis.a154;

import irvine.oeis.gf.GfSequence;

/**
 * A154640 a(n) is the number of spheres that are added in the n-th generation of Apollonian packing of three-dimensional spheres, starting with five mutually tangent spheres and using "strategy (a)" to count them (see the reference).
 * @author Gregory Morse
 */
public class A154640 extends GfSequence {

  /** Construct the sequence. */
  public A154640() {
    super(0, "((((5*(1 - x))*((1 - x) - (3*(x^(2)))))/(((1 - (3*x)) - (3*(x^(2)))) + (6*(x^(3))))) + 0)");
  }
}
