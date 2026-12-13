package irvine.oeis.a389;

import irvine.oeis.a228.A228058;
import irvine.oeis.a350.A350388;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A389160 a(n) = A350388(A228058(n)), where A350388(x) is the largest unitary divisor of x that is a square, and A228058 gives the numbers satisfying Euler's condition for odd perfect numbers.
 * @author Gregory Morse
 */
public class A389160 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A389160() {
    super(1, new A228058(), new A350388()::a);
  }
}
