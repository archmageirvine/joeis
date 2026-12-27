package irvine.oeis.a140;

import irvine.math.function.Functions;
import irvine.oeis.transform.SingleTransformSequence;

/**
 * A140748 a(n) is the number of divisors of n that are not coprime to the next larger divisor of n.
 * @author Gregory Morse
 */
public class A140748 extends SingleTransformSequence {

  /** Construct the sequence. */
  public A140748() {
    super(1, (t, n) -> Functions.SIGMA0.z(n).subtract(1).subtract(t), "", new A140747());
  }
}
