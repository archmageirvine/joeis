package irvine.oeis.a088;

import irvine.oeis.SelfQuotientSequence;

/**
 * A088779 a(n) = A088780(n+1)/A088780(n).
 * @author Georg Fischer
 */
public class A088779 extends SelfQuotientSequence {

  /** Construct the sequence. */
  public A088779() {
    super(1, new A088780());
  }
}
