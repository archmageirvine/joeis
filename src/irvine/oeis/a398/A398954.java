package irvine.oeis.a398;

import irvine.oeis.a000.A000040;
import irvine.oeis.closure.DistinctMultiplicativeClosureSequence;

/**
 * A398954 7-rough squarefree numbers: squarefree numbers whose prime factors are all greater than 5.
 * @author Gregory Morse
 */
public class A398954 extends DistinctMultiplicativeClosureSequence {

  /** Construct the sequence. */
  public A398954() {
    super(1, new A000040().skip(3));
  }
}
