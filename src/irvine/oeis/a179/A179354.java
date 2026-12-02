package irvine.oeis.a179;

import irvine.oeis.BandedPermutation;

/**
 * A179354 Number of permutations of 1..n with i-8&lt;=p(i)&lt;=i+7.
 * @author Gregory Morse
 */
public class A179354 extends BandedPermutation {

  /** Construct the sequence. */
  public A179354() {
    super(8, 7);
    skip(1);
    setOffset(1);
  }
}
