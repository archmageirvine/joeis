package irvine.oeis.a058;

import irvine.oeis.LambdaSequence;

/**
 * A058474 Squares composed of digits {0,1,9}, not ending with zero.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A058474 extends LambdaSequence {

  /** Construct the sequence. */
  public A058474() {
    this(new A058473());
  }

  private A058474(final A058473 roots) {
    super(1, n -> roots.a(n).square());
  }
}
