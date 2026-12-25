package irvine.oeis.a136;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.MarkedCycleTriangle;

/**
 * A136394 Triangle read by rows: T(n,k) is the number of permutations of an n-set having k cycles of size &gt; 1 (0&lt;=k&lt;=floor(n/2)).
 * @author Gregory Morse
 */
public class A136394 extends MarkedCycleTriangle {

  /** Construct the sequence. */
  public A136394() {
    super(0, n -> n / 2, n -> n == 1 ? Z.ZERO : Functions.FACTORIAL.z(n - 1));
  }
}
