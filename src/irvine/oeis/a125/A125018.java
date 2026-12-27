package irvine.oeis.a125;

import irvine.oeis.FilterSequence;

/**
 * A125018 Numbers == 1 (mod 4) with a unique partition as a sum of 2 squares x^2 + y^2.
 * @author Gregory Morse
 */
public class A125018 extends FilterSequence {

  /** Construct the sequence. */
  public A125018() {
    super(1, new A125022(), k -> k.mod(4) == 1);
  }
}
