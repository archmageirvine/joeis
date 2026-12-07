package irvine.oeis.a179;

import irvine.oeis.BandedPermutation;

/**
 * A179361 Number of permutations of 1..n with i-9&lt;=p(i)&lt;=i+8.
 * @author Gregory Morse
 */
public class A179361 extends BandedPermutation {

  /** Construct the sequence. */
  public A179361() {
    super(9, 8);
    skip(1);
    setOffset(1);
  }
}
