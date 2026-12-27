package irvine.oeis.a039;

import irvine.math.function.Functions;
import irvine.oeis.FiniteTriangularIntersection;

/**
 * A039595 Positive Fibonacci numbers that are also triangular numbers.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A039595 extends FiniteTriangularIntersection {

  /** Construct the sequence. */
  public A039595() {
    super(1, 4, 1, Functions.FIBONACCI::z, false);
  }
}
