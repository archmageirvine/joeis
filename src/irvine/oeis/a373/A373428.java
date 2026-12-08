package irvine.oeis.a373;

import irvine.math.function.Functions;

/**
 * A373428 Triangle read by rows: Coefficients of the polynomials S2(n, x) * EZ(n, x), where S2 denote the Stirling set polynomials and EZ the Eulerian zig-zag polynomials A205497.
 * set polynomials and EZ the Eulerian zig-zag polynomials A205497.
 * @author Gregory Morse
 */
public class A373428 extends ZigZagEulerianProductSequence {

  /** Construct the sequence. */
  public A373428() {
    super(n -> n, n -> factor(n, k -> Functions.STIRLING2.z(n, k)));
  }
}
