package irvine.oeis.a179;

import irvine.oeis.BandedPermutation;

/**
 * A179360 Number of permutations of 1..n with i-9&lt;=p(i)&lt;=i+7.
 * @author Gregory Morse
 */
public class A179360 extends BandedPermutation {

  /** Construct the sequence. */
  public A179360() {
    super(9, 7);
    skip(1);
    setOffset(1);
  }
}
