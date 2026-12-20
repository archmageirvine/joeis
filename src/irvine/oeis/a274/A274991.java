package irvine.oeis.a274;

import irvine.oeis.HyperoperationSequence;

/**
 * A274991 a(n) = 2[n](n+3).
 * @author Georg Fischer
 */
public class A274991 extends HyperoperationSequence {

  /** Construct the sequence. */
  public A274991() {
    super(0, n -> hyper(n, 2, n + 3));
  }
}
