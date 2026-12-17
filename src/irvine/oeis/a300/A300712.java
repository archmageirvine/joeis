package irvine.oeis.a300;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedThreeSquares;

/**
 * A300712 Number of ways to write n as x^2 + y^2 + z^2 + w^2 with x,y,z,w nonnegative integers such that 3*x or y is a square and x - y is twice a square.
 * @author Gregory Morse
 */
public class A300712 extends RestrictedThreeSquares {

  /** Construct the sequence. */
  public A300712() {
    super(0, x -> x * x, (x, y, z, w) -> z <= w && x >= y && (x - y) % 2 == 0 && Predicates.SQUARE.is((x - y) / 2) && (Predicates.SQUARE.is(3 * x) || Predicates.SQUARE.is(y)));
  }
}
