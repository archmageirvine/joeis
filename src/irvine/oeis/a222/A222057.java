package irvine.oeis.a222;

import irvine.math.function.Functions;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A222057 Triangle read by rows: coefficients of harmonic-geometric polynomials.
 * @author Gregory Morse
 */
public class A222057 extends LambdaTriangle {

  /** Construct the sequence. */
  public A222057() {
    super(1, 1, 1, (n, k) -> Functions.STIRLING2.z(n, k).multiply(Functions.STIRLING1.z(k + 1, 2).abs()));
  }
}
