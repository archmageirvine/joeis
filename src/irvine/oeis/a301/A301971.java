package irvine.oeis.a301;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductDiagonal;

/**
 * A301971 a(n) = [x^n] Product_{k&gt;=1} 1/(1 - x^prime(k))^n.
 * @author Gregory Morse
 */
public class A301971 extends EulerProductDiagonal {

  /** Construct the sequence. */
  public A301971() {
    super((n, j, r) -> Predicates.PRIME.is(j) ? Z.valueOf(n) : Z.ZERO);
  }
}
