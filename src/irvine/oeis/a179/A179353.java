package irvine.oeis.a179;

import irvine.oeis.BandedPermutation;

/**
 * A179353 Number of permutations of 1..n with i-8&lt;=p(i)&lt;=i+6.
 * @author Gregory Morse
 */
public class A179353 extends BandedPermutation {

  /** Construct the sequence. */
  public A179353() {
    super(8, 6);
    skip(1);
    setOffset(1);
  }
}
