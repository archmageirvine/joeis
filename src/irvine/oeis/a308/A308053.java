package irvine.oeis.a308;

import irvine.oeis.PowerfulPartSequence;
import irvine.oeis.a356.A356871;

/**
 * A308053 Coreful abundant numbers: numbers k such that csigma(k) &gt; 2*k, where csigma(k) is the sum of the coreful divisors of k (A057723).
 * @author Gregory Morse
 */
public class A308053 extends PowerfulPartSequence {

  /** Construct the sequence. */
  public A308053() {
    super(1, new A356871());
  }
}
