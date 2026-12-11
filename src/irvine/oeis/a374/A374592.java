package irvine.oeis.a374;

import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A374592 Numbers k such that 3*k^4 - 3*k^2 + 1 is prime.
 * @author Gregory Morse
 */
public class A374592 extends FilterSequence {

  /** Construct the sequence. */
  public A374592() {
    super(1, new A001477(), k -> k.pow(4).multiply(3).subtract(k.square().multiply(3)).add(1).isPrime());
  }
}
