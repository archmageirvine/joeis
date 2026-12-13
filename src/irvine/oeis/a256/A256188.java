package irvine.oeis.a256;

import irvine.oeis.IncreasingLabelExpansion;

/**
 * A256188 In positive integers: replace k*(k+1)/2 with the first k numbers.
 * @author Gregory Morse
 */
public class A256188 extends IncreasingLabelExpansion {

  /** Construct the sequence. */
  public A256188() {
    super(k -> Math.multiplyExact(k, k + 1) / 2, 1);
  }
}
