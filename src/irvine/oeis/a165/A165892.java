package irvine.oeis.a165;

import irvine.math.z.Z;
import irvine.oeis.FiniteTriangularIntersection;

/**
 * A165892 Triangular numbers of form n(n+2)(n+4).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A165892 extends FiniteTriangularIntersection {

  /** Construct the sequence. */
  public A165892() {
    super(1, 9, 0, k -> Z.valueOf(k).multiply(k + 2).multiply(k + 4), false);
  }
}
