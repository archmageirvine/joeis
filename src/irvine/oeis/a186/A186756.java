package irvine.oeis.a186;

import irvine.math.function.Functions;
import irvine.oeis.triangle.MarkedCycleTriangle;

/**
 * A186756 Triangle read by rows: T(n,k) is the number of permutations of {1,2,...,n} having k nonincreasing cycles (0&lt;=k&lt;=floor(n/3)). A cycle (b(1), b(2), ...) is said to be increasing if, when written with its smallest element in the first position, it satisfies b(1) &lt; b(2) &lt; b(3) &lt; ... .
 * @author Gregory Morse
 */
public class A186756 extends MarkedCycleTriangle {

  /** Construct the sequence. */
  public A186756() {
    super(0, n -> n / 3, n -> Functions.FACTORIAL.z(n - 1).subtract(1));
  }
}
