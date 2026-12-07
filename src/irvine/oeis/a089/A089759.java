package irvine.oeis.a089;

import irvine.math.function.Functions;
import irvine.oeis.triangle.LambdaArray;

/**
 * A089759 Table T(n,k), 0&lt;=k, 0&lt;=n, read by antidiagonals, defined by T(n,k) = (k*n)! / (n!)^k.
 * @author Gregory Morse
 */
public class A089759 extends LambdaArray {

  /** Construct the sequence. */
  public A089759() {
    super(0, (n, k) -> Functions.FACTORIAL.z((long) n * k).divide(Functions.FACTORIAL.z(n).pow(k)));
  }
}
