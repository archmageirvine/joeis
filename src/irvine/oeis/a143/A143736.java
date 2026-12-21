package irvine.oeis.a143;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000045;

/**
 * A143736 Numbers n such that if f[n] = n-th Fibonacci number then f[n]-n=prime and f[n]+n=prime.
 * @author Georg Fischer
 */
public class A143736 extends FilterSequence {

  /** Construct the sequence. */
  public A143736() {
    super(1, new A000045(), (n, f) -> f.subtract(n).isProbablePrime() && f.add(n).isProbablePrime());
  }
}
