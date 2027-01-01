package irvine.oeis.a332;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A332772 Numbers k &gt; 0 such that 30k +- 7 is prime.
 * @author Gregory Morse
 */
public class A332772 extends FilterSequence {

  /** Construct the sequence. */
  public A332772() {
    super(1, new A000027(), k -> k.multiply(30).subtract(7).isProbablePrime() && k.multiply(30).add(7).isProbablePrime());
  }
}
