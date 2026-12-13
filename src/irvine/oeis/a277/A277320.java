package irvine.oeis.a277;

import irvine.oeis.triangle.LambdaArray;

/**
 * A277320
 * @author Gregory Morse
 */
public class A277320 extends LambdaArray {

  /** Construct the sequence. */
  public A277320() {
    super(1, 1, 1, -1, (n, k) -> A277199.product(k, n));
  }
}
