package irvine.oeis.a052;

import irvine.oeis.gf.GfSequence;

/**
 * A052280 Number of 4 X 4 stochastic matrices under row and column permutations.
 * @author Gregory Morse
 */
public class A052280 extends GfSequence {

  // Burnside average over pairs of cycle types in S_4. For an action
  // of order h, the fixed polytope has vertices among orbit averages
  // of permutation matrices, so its Ehrhart series has denominator
  // dividing (1-x^h)^(d+1). Here d = sum gcd(i,j) over cycle pairs
  // minus the number of row and column cycles plus one. Enumerating
  // fixed matrices for sums 0..h(d+1)-1 determines each numerator.

  /** Construct the sequence. */
  public A052280() {
    super(0, "(1-2*x+3*x^2+x^3+14*x^4+6*x^5+71*x^6+56*x^7+190*x^8+154*x^9+306*x^10+222*x^11+349*x^12+191*x^13+256*x^14+108*x^15+117*x^16+32*x^17+31*x^18+x^19+5*x^20-x^21+x^22)/((1-x)^3*(1-x^2)^2*(1-x^3)^2*(1-x^4)^2*(1-x^6))");
  }
}
