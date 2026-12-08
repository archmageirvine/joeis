package irvine.oeis.a373;

import irvine.math.function.Functions;

/**
 * A373429 Triangle read by rows: Coefficients of the polynomials S1(n, x) * EZ(n, x), where S1 denote the Stirling1 polynomials and EZ the Eulerian zig-zag polynomials A205497.
 * polynomials and EZ the Eulerian zig-zag polynomials A205497.
 * @author Gregory Morse
 */
public class A373429 extends ZigZagEulerianProductSequence {

  /** Construct the sequence. */
  public A373429() {
    super(n -> n, n -> factor(n, k -> Functions.STIRLING1.z(n, k)));
  }
}
