package irvine.oeis.a179;

import irvine.oeis.BandedPermutation;

/**
 * A179358 Number of permutations of 1..n with i-9&lt;=p(i)&lt;=i+5.
 * @author Gregory Morse
 */
public class A179358 extends BandedPermutation {

  /** Construct the sequence. */
  public A179358() {
    super(9, 5);
    skip(1);
    setOffset(1);
  }
}
