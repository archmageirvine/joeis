package irvine.oeis.a325;

import irvine.oeis.a034.A034460;
import irvine.oeis.a228.A228058;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A325823 Sum of unitary proper divisors of A228058(n): a(n) = A034460(A228058(n)).
 * @author Gregory Morse
 */
public class A325823 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A325823() {
    super(1, new A228058(), new A034460()::a);
  }
}
