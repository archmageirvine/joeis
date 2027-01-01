package irvine.oeis.a112;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A112544 Denominators of fractions n/k in array by antidiagonals.
 * @author Gregory Morse
 */
public class A112544 extends LambdaArray {

  /** Construct the sequence. */
  public A112544() {
    super(1, 1, 1, 1, (n, k) -> Z.valueOf(k / Functions.GCD.i(n, k)));
  }
}
