package irvine.oeis.a308;

import irvine.oeis.FilterPositionSequence;

/**
 * A308127 Non-coreful abundant numbers: numbers k such that ncsigma(k) &gt; k, where ncsigma(k) is the sum of the non-coreful divisors of k (A308135).
 * @author Gregory Morse
 */
public class A308127 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A308127() {
    super(1, 1, new A308135(), (n, v) -> v.compareTo(n) > 0);
  }
}
