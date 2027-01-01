package irvine.oeis.a255;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A255730 Numbers k such that k^k - (k-1)^k + k is prime.
 * @author Gregory Morse
 */
public class A255730 extends FilterSequence {

  /** Construct the sequence. */
  public A255730() {
    super(1, new A000027(), k -> k.pow(k).subtract(k.subtract(1).pow(k)).add(k).isProbablePrime());
  }
}
