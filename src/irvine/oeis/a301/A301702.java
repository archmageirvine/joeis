package irvine.oeis.a301;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductDiagonal;

/**
 * A301702 a(n) = [x^n] Product_{k&gt;=0} 1/(1 - x^(2^k))^n.
 * @author Gregory Morse
 */
public class A301702 extends EulerProductDiagonal {

  /** Construct the sequence. */
  public A301702() {
    super((n, j, r) -> Predicates.POWER_OF_TWO.is(j) ? Z.valueOf(n) : Z.ZERO);
  }
}
