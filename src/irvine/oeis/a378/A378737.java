package irvine.oeis.a378;

import irvine.oeis.FilterSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a005.A005101;

/**
 * A378737 Abundant numbers k for which A378665(k) &gt; A378664(k).
 * @author Gregory Morse
 */
public class A378737 extends FilterSequence {

  private static final A378664 A664 = new A378664();
  private static final A378665 A665 = new A378665();

  protected A378737(final Sequence seq) {
    super(1, seq, n -> A665.a(n).compareTo(A664.a(n)) > 0);
  }

  /** Construct the sequence. */
  public A378737() {
    this(new A005101());
  }
}
