package irvine.oeis.a027;

import irvine.math.function.Functions;
import irvine.oeis.FiniteTriangularIntersection;

/**
 * A027568 Numbers that are both triangular and tetrahedral.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A027568 extends FiniteTriangularIntersection {

  /** Construct the sequence. */
  public A027568() {
    super(1, 6, 0, Functions.TETRAHEDRAL::z, false);
  }
}
