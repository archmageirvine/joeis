package irvine.oeis.a103;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a019.A019565;

/**
 * A103801 Indices n such that A019565(n)+/-2 are both primes.
 * @author Gregory Morse
 */
public class A103801 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A103801() {
    super(1, 0, new A019565(), k -> k.subtract(2).isProbablePrime() && k.add(2).isProbablePrime());
  }
}
