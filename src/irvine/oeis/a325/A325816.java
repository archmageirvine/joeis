package irvine.oeis.a325;

import irvine.math.function.Functions;
import irvine.oeis.a324.A324213;
import irvine.oeis.transform.SingleTransformSequence;

/**
 * A325816 Number of ways to form the sum sigma(n) = x+y, so that n-x and n-y are not coprime, with x and y in range 0..sigma(n).
 * @author Gregory Morse
 */
public class A325816 extends SingleTransformSequence {

  /** Construct the sequence. */
  public A325816() {
    super(1, (k, n) -> Functions.SIGMA1.z(n).add(1).subtract(k), new A324213());
  }
}
