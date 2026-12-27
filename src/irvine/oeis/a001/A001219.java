package irvine.oeis.a001;

import irvine.math.function.Functions;
import irvine.oeis.FiniteTriangularIntersection;

/**
 * A001219 Triangular numbers of form a*(a+1)*(a+2).
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A001219 extends FiniteTriangularIntersection {

  /** Construct the sequence. */
  public A001219() {
    super(1, 7, 0, k -> Functions.TETRAHEDRAL.z(k).multiply(6), false);
  }
}
