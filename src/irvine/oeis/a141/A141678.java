package irvine.oeis.a141;

import irvine.math.function.Functions;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A141678 Symmetrical triangle of coefficients based on invert transform of A001906.
 * @author Gregory Morse
 */
public class A141678 extends LambdaTriangle {

  /** Construct the sequence. */
  public A141678() {
    super(1, (n, k) -> Functions.FIBONACCI.z(2L * k + 2).multiply(Functions.FIBONACCI.z(2L * (n - k) + 2)));
  }
}
