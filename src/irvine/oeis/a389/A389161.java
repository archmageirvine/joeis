package irvine.oeis.a389;

import irvine.oeis.a228.A228058;
import irvine.oeis.a350.A350389;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A389161 a(n) = A350389(A228058(n)), where A350389(x) is the largest unitary divisor of x that is an exponentially odd number, and A228058 gives the numbers satisfying Euler's condition for odd perfect numbers.
 * @author Gregory Morse
 */
public class A389161 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A389161() {
    super(1, new A228058(), new A350389()::a);
  }
}
