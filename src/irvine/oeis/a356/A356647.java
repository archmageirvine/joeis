package irvine.oeis.a356;

import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a000.A000120;
import irvine.oeis.a087.A087118;

/**
 * A356647 Concatenation of runs {y..x} for each x&gt;=1, using each y from 1 to x before moving on to the next value for x.
 * @author Gregory Morse
 */
public class A356647 extends LambdaSequence {

  /** Construct the sequence. */
  public A356647() {
    this(DirectSequence.create(new A000120()), DirectSequence.create(new A087118()));
  }

  private A356647(final DirectSequence outer, final DirectSequence inner) {
    super(1, n -> outer.a(inner.a(n + 1)));
  }
}
