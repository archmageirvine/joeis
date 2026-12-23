package irvine.oeis.a100;

import irvine.math.z.Z;

import irvine.oeis.triangle.LambdaTriangle;
import irvine.oeis.triangle.PowerSeriesArray;
import java.util.function.BiFunction;

/**
 * A100224 Triangle, read by rows, of the coefficients of [x^k] in G100224(x)^n such that the row sums are 2^n-1 for n&gt;0, where G100224(x) is the g.f. of A100224.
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
