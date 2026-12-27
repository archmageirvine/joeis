package irvine.oeis.a058;

import irvine.oeis.LambdaSequence;

/**
 * A058456 Squares composed of digits {0,8,9}, not ending with zero.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A058456 extends LambdaSequence {

  /** Construct the sequence. */
  public A058456() {
    this(new A058455());
  }

  private A058456(final A058455 roots) {
    super(1, n -> roots.a(n).square());
  }
}
