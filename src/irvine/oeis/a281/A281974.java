package irvine.oeis.a281;

import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005117;

/**
 * A281974 Squarefree numbers excluding twin primes.
 * @author Gregory Morse
 */
public class A281974 extends FilterSequence {

  /** Construct the sequence. */
  public A281974() {
    super(1, new A005117(), n -> !n.isProbablePrime() || (!n.add(2).isProbablePrime() && !n.subtract(2).abs().isProbablePrime()));
  }
}
