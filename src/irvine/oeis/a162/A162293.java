package irvine.oeis.a162;

import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A162293 Numbers k such that k^2*(k-1)-1 is prime.
 * @author Gregory Morse
 */
public class A162293 extends FilterSequence {

  /** Construct the sequence. */
  public A162293() {
    super(1, new A001477(), k -> k.square().multiply(k.subtract(1)).subtract(1).isPrime());
  }
}
