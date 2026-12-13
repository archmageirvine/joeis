package irvine.oeis.a389;

import irvine.oeis.a228.A228058;
import irvine.oeis.a351.A351569;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A389201 a(n) = A351569(A228058(n)), where A351569(x) is the sum of divisors of the largest unitary divisor of x that is an exponentially odd number, and A228058 gives the numbers satisfying Euler's condition for odd perfect numbers.
 * @author Gregory Morse
 */
public class A389201 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A389201() {
    super(1, new A228058(), new A351569()::a);
  }
}
