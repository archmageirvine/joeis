package irvine.oeis.a373;

import irvine.math.function.Functions;

/**
 * A373427 Triangle read by rows: Coefficients of the polynomials SC(n, x) * EZ(n, x), where SC denote the Stirling cycle polynomials and EZ the Eulerian zig-zag polynomials A205497.
 * cycle polynomials and EZ the Eulerian zig-zag polynomials A205497.
 * @author Gregory Morse
 */
public class A373427 extends ZigZagEulerianProductSequence {

  /** Construct the sequence. */
  public A373427() {
    super(n -> n, n -> factor(n, k -> Functions.STIRLING1.z(n, k).abs()));
  }
}
