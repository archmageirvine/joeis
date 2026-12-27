package irvine.oeis.a379;

import irvine.oeis.a039.A039702;

/**
 * A379404 Rectangular array, by descending antidiagonals: the Type 2 runlength index array of A039702 (primes mod 4); see Comments.
 * @author Gregory Morse
 */
public class A379404 extends A379046 {

  /** Construct the sequence. */
  public A379404() {
    super(new A039702(), true);
  }
}
