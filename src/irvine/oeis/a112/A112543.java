package irvine.oeis.a112;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A112543 Numerators of fractions n/k in array by antidiagonals.
 * @author Gregory Morse
 */
public class A112543 extends LambdaArray {

  /** Construct the sequence. */
  public A112543() {
    super(1, 1, 1, 1, (n, k) -> Z.valueOf(n / Functions.GCD.i(n, k)));
  }
}
