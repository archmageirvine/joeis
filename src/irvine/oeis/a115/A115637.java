package irvine.oeis.a115;

import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a000.A000695;
import irvine.oeis.a035.A035327;

/**
 * A115637 In the binary expansion of n+2, transform 0-&gt;1 and 1-&gt;0 then interpret as base 4.
 * @author Gregory Morse
 */
public class A115637 extends LambdaSequence {

  /** Construct the sequence. */
  public A115637() {
    this(DirectSequence.create(new A000695()), DirectSequence.create(new A035327()));
  }

  private A115637(final DirectSequence outer, final DirectSequence inner) {
    super(0, n -> outer.a(inner.a(n + 2)));
  }
}
