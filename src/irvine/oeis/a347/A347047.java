package irvine.oeis.a347;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a338.A338904;

/**
 * A347047 Smallest squarefree semiprime whose prime indices sum to n.
 * @author Gregory Morse
 */
public class A347047 extends LambdaSequence {

  /** Construct the sequence. */
  public A347047() {
    super(3, n -> A338904.row(Math.toIntExact(n), true)[0]);
  }
}
