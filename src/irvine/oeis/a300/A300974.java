package irvine.oeis.a300;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductDiagonal;

/**
 * A300974 a(n) = [x^n] Product_{k&gt;=1} 1/(1 - x^(k^2))^n.
 * @author Gregory Morse
 */
public class A300974 extends EulerProductDiagonal {

  /** Construct the sequence. */
  public A300974() {
    super((n, j, r) -> Predicates.SQUARE.is(j) ? Z.valueOf(n) : Z.ZERO);
  }
}
