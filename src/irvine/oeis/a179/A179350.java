package irvine.oeis.a179;

import irvine.oeis.BandedPermutation;

/**
 * A179350 Number of permutations of 1..n with i-8&lt;=p(i)&lt;=i+3.
 * @author Gregory Morse
 */
public class A179350 extends BandedPermutation {

  /** Construct the sequence. */
  public A179350() {
    super(8, 3);
    skip(1);
    setOffset(1);
  }
}
