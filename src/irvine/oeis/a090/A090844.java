package irvine.oeis.a090;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A090844 Square array of numbers read by antidiagonals with T(n,k)=((k+3)(k+1)^n-2*0^n)/(k+1).
 * @author Gregory Morse
 */
public class A090844 extends LambdaArray {

  /** Construct the sequence. */
  public A090844() {
    super(0, (n, k) -> n == 0 ? Z.ONE : Z.valueOf(k + 1L).pow(n - 1).multiply(k + 3L));
  }
}
