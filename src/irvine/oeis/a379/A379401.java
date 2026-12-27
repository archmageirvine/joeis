package irvine.oeis.a379;

import irvine.oeis.a039.A039701;

/**
 * A379401 Rectangular array, read by descending antidiagonals: the Type 1 runlength index array of A039701 (primes mod 3); see Comments.
 * @author Gregory Morse
 */
public class A379401 extends A379046 {

  /** Construct the sequence. */
  public A379401() {
    super(new A039701(), false);
  }
}
