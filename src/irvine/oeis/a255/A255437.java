package irvine.oeis.a255;

import irvine.oeis.IncreasingLabelExpansion;

/**
 * A255437 In positive integers: replace k^2 with the first k odd numbers.
 * @author Gregory Morse
 */
public class A255437 extends IncreasingLabelExpansion {

  /** Construct the sequence. */
  public A255437() {
    super(k -> Math.multiplyExact(k, k), 2);
  }
}
