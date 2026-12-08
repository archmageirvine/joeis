package irvine.oeis.a373;

import irvine.math.z.Binomial;

/**
 * A373572 Triangle read by rows: Coefficients of the polynomials P(n, x) * EZ(n, x), where P denote the signed Pascal polynomials and EZ the Eulerian zig-zag polynomials A205497.
 * Pascal polynomials and EZ the Eulerian zig-zag polynomials A205497.
 * @author Gregory Morse
 */
public class A373572 extends ZigZagEulerianProductSequence {

  /** Construct the sequence. */
  public A373572() {
    super(n -> n, n -> factor(n, k -> Binomial.binomial(n, k).multiply(((n - k) & 1) == 0 ? 1 : -1)));
  }
}
