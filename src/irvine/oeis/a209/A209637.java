package irvine.oeis.a209;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a054.A054429;

/**
 * A209637 Matula-numbers computed for rooted trees encoded by A071162 when interpreted in once-halved bit-tuple format.
 * @author Gregory Morse
 */
public class A209637 extends LambdaSequence {

  private static final A054429 REVERSE = new A054429();

  /** Construct the sequence. */
  public A209637() {
    super(0, n -> A209636.matula(REVERSE.a(n).longValueExact()), 1);
  }
}
