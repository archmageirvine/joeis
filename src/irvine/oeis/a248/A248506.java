package irvine.oeis.a248;

import irvine.math.function.Functions;
import irvine.oeis.FiniteTriangularIntersection;

/**
 * A248506 Lucas numbers that are also triangular numbers.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A248506 extends FiniteTriangularIntersection {

  /** Construct the sequence. */
  public A248506() {
    super(1, 3, 0, Functions.LUCAS::z, false);
  }
}
