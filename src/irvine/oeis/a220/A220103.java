package irvine.oeis.a220;

import irvine.math.function.Functions;
import irvine.oeis.FiniteTriangularIntersection;

/**
 * A220103 Triangular numbers that are also Jacobsthal numbers (A001045).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A220103 extends FiniteTriangularIntersection {

  /** Construct the sequence. */
  public A220103() {
    super(1, 5, 0, Functions.JACOBSTHAL::z, false);
  }
}
