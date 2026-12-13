package irvine.oeis.a389;

import irvine.oeis.a228.A228058;
import irvine.oeis.a351.A351568;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A389200 a(n) = A351568(A228058(n)), where A351568(x) is the sum of divisors of the largest unitary divisor of x that is a square, and A228058 gives the numbers satisfying Euler's condition for odd perfect numbers.
 * @author Gregory Morse
 */
public class A389200 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A389200() {
    super(1, new A228058(), new A351568()::a);
  }
}
