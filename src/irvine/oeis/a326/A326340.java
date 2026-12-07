package irvine.oeis.a326;

import irvine.oeis.recur.GeneratingFunctionSequence;

/**
 * A326340 Number of maximal simple graphs with vertices {1..n} and no crossing or nesting edges.
 * O.g.f.: (1 - x - x^2 - 2*x^3 + x^4)/(1 - 2*x - x^3).
 * @author Gregory Morse
 */
public class A326340 extends GeneratingFunctionSequence {

  /** Construct the sequence. */
  public A326340() {
    super(0, new long[] {1, -1, -1, -2, 1}, new long[] {1, -2, 0, -1});
  }
}
