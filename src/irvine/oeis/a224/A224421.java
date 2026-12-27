package irvine.oeis.a224;

import irvine.math.function.Functions;
import irvine.oeis.FiniteTriangularIntersection;

/**
 * A224421 The indices of tetrahedral numbers that are also triangular.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A224421 extends FiniteTriangularIntersection {

  /** Construct the sequence. */
  public A224421() {
    super(0, 6, 0, Functions.TETRAHEDRAL::z, true);
  }
}
