package irvine.oeis.a154;

import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A154112 Numbers k such that (k+1)^3 - k^2 is prime.
 * @author Gregory Morse
 */
public class A154112 extends FilterSequence {

  /** Construct the sequence. */
  public A154112() {
    super(1, new A001477(), k -> k.add(1).pow(3).subtract(k.square()).isPrime());
  }
}
