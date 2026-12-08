package irvine.oeis.a090;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A090842 Square array of numbers read by antidiagonals where T(n,k) = ((k+3)*(k+2)^n-2)/(k+1).
 * @author Gregory Morse
 */
public class A090842 extends LambdaArray {

  /** Construct the sequence. */
  public A090842() {
    super(0, (n, k) -> Z.valueOf(k + 2L).pow(n).multiply(k + 3L).subtract(2).divide(k + 1L));
  }
}
