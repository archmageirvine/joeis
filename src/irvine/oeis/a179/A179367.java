package irvine.oeis.a179;

import irvine.oeis.BandedPermutation;

/**
 * A179367 Number of permutations of 1..n with i-10&lt;=p(i)&lt;=i+7.
 * @author Gregory Morse
 */
public class A179367 extends BandedPermutation {

  /** Construct the sequence. */
  public A179367() {
    super(10, 7);
    skip(1);
    setOffset(1);
  }
}
