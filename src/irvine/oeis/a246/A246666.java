package irvine.oeis.a246;

import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A246666 Numbers n such that n^3 + (n+1)^3 + (n+3)^3 is prime.
 * @author Gregory Morse
 */
public class A246666 extends FilterSequence {

  /** Construct the sequence. */
  public A246666() {
    super(1, new A001477(), k -> k.pow(3).add(k.add(1).pow(3)).add(k.add(3).pow(3)).isPrime());
  }
}
