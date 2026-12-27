package irvine.oeis.a294;

import irvine.math.function.Functions;
import irvine.oeis.FiniteTriangularIntersection;

/**
 * A294369 Indices of Fibonacci numbers (A000045) that are triangular numbers (A000217).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A294369 extends FiniteTriangularIntersection {

  /** Construct the sequence. */
  public A294369() {
    super(1, 6, 0, Functions.FIBONACCI::z, true);
  }
}
