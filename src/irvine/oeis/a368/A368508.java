package irvine.oeis.a368;

import irvine.oeis.DirectSequence;
import irvine.oeis.TwoParameterFormSequence;
import irvine.oeis.a006.A006939;

/**
 * A368508 Powers of superprimorials S(k)^m such that both k &gt; 1 and m &gt; 1, where S(n) = A006939(n).
 * @author Gregory Morse
 */
public class A368508 extends TwoParameterFormSequence {
  /** Construct the sequence. */
  public A368508() {
    this(DirectSequence.forceCreate(0, new A006939()));
  }

  private A368508(final DirectSequence base) {
    super(1, 2, 2, (k, m) -> base.a(k).pow(m));
  }
}
