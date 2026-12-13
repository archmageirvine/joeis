package irvine.oeis.a389;

import irvine.oeis.a228.A228058;
import irvine.oeis.a326.A326127;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A389207 Sum of all other proper divisors except the squarefree part applied to the numbers satisfying Euler's condition for odd perfect numbers: a(n) = A326127(A228058(n)).
 * @author Gregory Morse
 */
public class A389207 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A389207() {
    super(1, new A228058(), new A326127()::a);
  }
}
