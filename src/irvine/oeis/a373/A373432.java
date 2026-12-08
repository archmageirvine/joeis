package irvine.oeis.a373;

import irvine.math.z.Binomial;

/**
 * A373432 Triangle read by rows. Coefficients of the polynomials P(n, x) * EZ(n, x), where P denote the Pascal polynomials and EZ the zig-zag Eulerian polynomials A205497.
 * polynomials and EZ the zig-zag Eulerian polynomials A205497.
 * @author Gregory Morse
 */
public class A373432 extends ZigZagEulerianProductSequence {

  /** Construct the sequence. */
  public A373432() {
    super(n -> n, n -> factor(n, k -> Binomial.binomial(n, k)));
  }
}
