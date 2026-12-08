package irvine.oeis.a373;

import irvine.math.function.Functions;

/**
 * A373426 Triangle read by rows: Coefficients of the polynomials L(n, x) * EZ(n, x), where L denote the unsigned Lah polynomials and EZ the Eulerian zig-zag polynomials A205497.
 * Lah polynomials and EZ the Eulerian zig-zag polynomials A205497.
 * @author Gregory Morse
 */
public class A373426 extends ZigZagEulerianProductSequence {

  /** Construct the sequence. */
  public A373426() {
    super(n -> n, n -> factor(n, k -> Functions.LAH.z(n, k).abs()));
  }
}
