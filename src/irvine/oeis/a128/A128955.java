package irvine.oeis.a128;

import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A128955 Numbers n such that n+(n+1)^3 is prime.
 * @author Gregory Morse
 */
public class A128955 extends FilterSequence {

  /** Construct the sequence. */
  public A128955() {
    super(1, new A001477(), k -> k.add(k.add(1).pow(3)).isPrime());
  }
}
