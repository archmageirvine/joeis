package irvine.oeis.a039;

import irvine.math.function.Functions;
import irvine.oeis.FiniteTriangularIntersection;

/**
 * A039596 Numbers that are simultaneously triangular and square pyramidal.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A039596 extends FiniteTriangularIntersection {

  /** Construct the sequence. */
  public A039596() {
    super(1, 5, 0, Functions.PYRAMIDAL::z, false);
  }
}
