package irvine.oeis.a143;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000045;

/**
 * A143736 Fibonacci numbers F(n) such that both F(n)-n and F(n)+n are prime.
 * @author Georg Fischer
 */
public class A143736 extends FilterSequence {

  /** Construct the sequence. */
  public A143736() {
    super(1, new A000045(), (n, f) -> f.subtract(n).isProbablePrime() && f.add(n).isProbablePrime());
  }
}
