package irvine.oeis.a300;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductDiagonal;

/**
 * A300975 a(n) = [x^n] Product_{k&gt;=1} 1/(1 - x^(k^3))^n.
 * @author Gregory Morse
 */
public class A300975 extends EulerProductDiagonal {

  /** Construct the sequence. */
  public A300975() {
    super((n, j, r) -> Predicates.CUBE.is(j) ? Z.valueOf(n) : Z.ZERO);
  }
}
