package irvine.oeis.a125;

import irvine.oeis.LambdaSequence;

/**
 * A125788 A diagonal of table A125781: a(n) = A125781(n,n+1).
 * @author Gregory Morse
 */
public class A125788 extends LambdaSequence {

  /** Construct the sequence. */
  public A125788() {
    super(0, new A125781().diagonal(0, 1));
  }
}
