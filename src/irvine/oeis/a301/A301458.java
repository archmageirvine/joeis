package irvine.oeis.a301;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductDiagonal;

/**
 * A301458 a(n) = [x^n] Product_{k&gt;=1} 1/(1 - x^(k*(k+1)/2))^n.
 * @author Gregory Morse
 */
public class A301458 extends EulerProductDiagonal {

  /** Construct the sequence. */
  public A301458() {
    super((n, j, r) -> Predicates.TRIANGULAR.is(j) ? Z.valueOf(n) : Z.ZERO);
  }
}
