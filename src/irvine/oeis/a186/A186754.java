package irvine.oeis.a186;

import irvine.math.z.Z;
import irvine.oeis.triangle.MarkedCycleTriangle;

/**
 * A186754 Triangle read by rows: T(n,k) is the number of permutations of {1,2,...,n} having k increasing cycles (0&lt;=k&lt;=n). A cycle (b(1), b(2), ...) is said to be increasing if, when written with its smallest element in the first position, it satisfies b(1) &lt; b(2) &lt; b(3) &lt; ... .
 * @author Gregory Morse
 */
public class A186754 extends MarkedCycleTriangle {

  /** Construct the sequence. */
  public A186754() {
    super(0, n -> n, n -> Z.ONE);
  }
}
