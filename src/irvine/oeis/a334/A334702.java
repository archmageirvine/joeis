package irvine.oeis.a334;

import irvine.math.z.Binomial;
import irvine.oeis.triangle.LambdaArray;

/**
 * A334702 Array read by antidiagonals: T(n,k) = binomial(n*k,3), n&gt;=0, k&gt;=0.
 * @author Gregory Morse
 */
public class A334702 extends LambdaArray {

  /** Construct the sequence. */
  public A334702() {
    super(0, (n, k) -> Binomial.binomial((long) n * k, 3));
  }
}
