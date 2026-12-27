package irvine.oeis.a053;

import irvine.math.function.Functions;
import irvine.oeis.FiniteTriangularIntersection;

/**
 * A053611 Numbers k such that 1 + 4 + 9 + ... + k^2 = 1 + 2 + 3 + ... + m for some m.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A053611 extends FiniteTriangularIntersection {

  /** Construct the sequence. */
  public A053611() {
    super(1, 4, 1, Functions.PYRAMIDAL::z, true);
  }
}
