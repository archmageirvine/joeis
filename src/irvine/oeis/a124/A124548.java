package irvine.oeis.a124;

import irvine.oeis.LambdaSequence;

/**
 * A124548 Secondary diagonal of rectangular table A124540: a(n) = A124540(n+1,n).
 * @author Gregory Morse
 */
public class A124548 extends LambdaSequence {

  /** Construct the sequence. */
  public A124548() {
    super(0, new A124540().diagonal(1, 0));
  }
}
