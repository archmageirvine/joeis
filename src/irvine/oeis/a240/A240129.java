package irvine.oeis.a240;

import irvine.math.function.Functions;
import irvine.oeis.FiniteTriangularIntersection;

/**
 * A240129 Triangular numbers that are squares of triangular numbers.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A240129 extends FiniteTriangularIntersection {

  /** Construct the sequence. */
  public A240129() {
    super(1, 3, 0, k -> Functions.TRIANGULAR.z(k).square(), false);
  }
}
