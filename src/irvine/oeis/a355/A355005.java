package irvine.oeis.a355;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A355005 Table read by rows. T(n, k) = n*((k + n)!)^2/((k + n)*(n!)^2*k!) for n &gt; 0 and T(0, 0) = 1.
 * @author Gregory Morse
 */
public class A355005 extends LambdaTriangle {

  /** Construct the sequence. */
  public A355005() {
    super(0, (n, k) -> n == 0 ? Z.ONE : Functions.LAH.z(n + k, n).abs());
  }
}
