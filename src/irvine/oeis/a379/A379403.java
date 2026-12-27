package irvine.oeis.a379;

import irvine.oeis.a039.A039702;

/**
 * A379403 Rectangular array, read by descending antidiagonals: the Type 1 runlength index array of A039702 (primes mod 4); see Comments.
 * @author Gregory Morse
 */
public class A379403 extends A379046 {

  /** Construct the sequence. */
  public A379403() {
    super(new A039702(), false);
  }
}
