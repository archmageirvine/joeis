package irvine.oeis.a302;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductDiagonal;

/**
 * A302836 a(n) = [x^n] Product_{k&gt;=1} 1/(1 - n*x^(k^2)).
 * @author Gregory Morse
 */
public class A302836 extends EulerProductDiagonal {

  /** Construct the sequence. */
  public A302836() {
    super((n, j, r) -> Predicates.SQUARE.is(j) ? Z.valueOf(n).pow(r) : Z.ZERO);
  }
}
