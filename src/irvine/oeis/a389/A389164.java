package irvine.oeis.a389;

import irvine.oeis.a048.A048250;
import irvine.oeis.a228.A228058;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A389164 Sum of the squarefree divisors of the numbers satisfying Euler's condition for odd perfect numbers: a(n) = A048250(A228058(n)).
 * @author Gregory Morse
 */
public class A389164 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A389164() {
    super(1, new A228058(), new A048250()::a);
  }
}
