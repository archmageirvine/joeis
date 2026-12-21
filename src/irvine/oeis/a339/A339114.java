package irvine.oeis.a339;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a338.A338904;

/**
 * A339114 Least semiprime whose prime indices sum to n.
 * @author Gregory Morse
 */
public class A339114 extends LambdaSequence {

  /** Construct the sequence. */
  public A339114() {
    super(2, n -> A338904.row(Math.toIntExact(n), false)[0]);
  }
}
