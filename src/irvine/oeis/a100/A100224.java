package irvine.oeis.a100;

import irvine.math.z.Z;

import irvine.oeis.triangle.LambdaTriangle;
import irvine.oeis.triangle.PowerSeriesArray;
import java.util.function.BiFunction;

/**
 * A100224 Triangle read by rows: T(n,k) = [x^k] F(x)^n for 0 &lt;= k &lt;= n, where F(x) is the g.f. of A100223. Row sums are 2^n-1 for n &gt; 0.
 * @author Gregory Morse
 */
public class A100224 extends LambdaTriangle {

  private static BiFunction<Integer, Integer, Z> powers() {
    final PowerSeriesArray powers = new PowerSeriesArray(new A100223()) { };
    return (n, k) -> powers.matrixElement(k, n);
  }

  /** Construct the sequence. */
  public A100224() {
    super(0, powers());
  }
}
