package irvine.oeis.a388;

import irvine.oeis.a003.A003557;
import irvine.oeis.a228.A228058;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A388997 Numbers satisfying Euler's condition for odd perfect numbers, divided by their largest squarefree divisor: a(n) = A003557(A228058(n)).
 * @author Gregory Morse
 */
public class A388997 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A388997() {
    super(1, new A228058(), new A003557()::a);
  }
}
