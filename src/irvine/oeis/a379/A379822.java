package irvine.oeis.a379;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A379822 Triangle read by rows: T(n, k) is the number of walks of length n on the Z X Z grid with unit steps in all four directions (NSWE) starting at (0, 0), and ending on the vertical line x = 0 if k = 0, or on the line x = k or x = -(n + 1 - k) if k &gt; 0.
 * @author Gregory Morse
 */
public class A379822 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A379822() {
    super(0, 0, 0, (n, k) -> Functions.BINOMIAL.z(Z.TWO.multiply(n), Z.valueOf(n).subtract(k)).add(Functions.BINOMIAL.z(Z.TWO.multiply(n), Z.valueOf(k).subtract(1))));
  }
}
