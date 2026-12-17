package irvine.oeis.a302;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductDiagonal;

/**
 * A302837 a(n) = [x^n] Product_{k&gt;=1} 1/(1 - n*x^prime(k)).
 * @author Gregory Morse
 */
public class A302837 extends EulerProductDiagonal {

  /** Construct the sequence. */
  public A302837() {
    super((n, j, r) -> Predicates.PRIME.is(j) ? Z.valueOf(n).pow(r) : Z.ZERO);
  }
}
