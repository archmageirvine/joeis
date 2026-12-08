package irvine.oeis.a373;

import irvine.oeis.a001.A001263;

/**
 * A373431 Triangle read by rows: Coefficients of the polynomials N(n, x) * EZ(n, x), where N denote the Narayana polynomials A131198 and EZ the Eulerian zig-zag polynomials A205497.
 * polynomials A131198 and EZ the Eulerian zig-zag polynomials A205497.
 * @author Gregory Morse
 */
public class A373431 extends ZigZagEulerianProductSequence {

  /** Construct the sequence. */
  public A373431() {
    super(n -> Math.max(0, n - 1), n -> {
      final A001263 narayana = new A001263();
      return factor(n - 1, k -> narayana.a(n, k + 1));
    });
  }
}
