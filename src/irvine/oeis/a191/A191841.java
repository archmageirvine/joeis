package irvine.oeis.a191;

import irvine.oeis.UnionSequence;

/**
 * A191841 Ordered sequence of nonnegative differences c*f-d*f where f and g are positive Fibonacci numbers (A000045) and {c,d}={1,2}.
 * @author Gregory Morse
 */
public class A191841 extends UnionSequence {

  /** Construct the sequence. */
  public A191841() {
    super(1, new A191839(), new A191840());
  }
}
