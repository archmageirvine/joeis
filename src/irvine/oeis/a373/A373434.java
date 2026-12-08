package irvine.oeis.a373;

import irvine.oeis.a173.A173018;

/**
 * A373434 Triangle read by rows: Coefficients of the Eulerian polynomials EC(n, x)*EZ(n, x), where EC denote the classical Eulerian and EZ the zig-zag Eulerian polynomials.
 * classical Eulerian and EZ the zig-zag Eulerian polynomials.
 * @author Gregory Morse
 */
public class A373434 extends ZigZagEulerianProductSequence {

  /** Construct the sequence. */
  public A373434() {
    super(n -> Math.max(0, n - 1), n -> {
      final A173018 eulerian = new A173018();
      return factor(n - 1, k -> eulerian.a(n, k));
    });
  }
}
