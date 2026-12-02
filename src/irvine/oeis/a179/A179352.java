package irvine.oeis.a179;

import irvine.oeis.BandedPermutation;

/**
 * A179352 Number of permutations of 1..n with i-8&lt;=p(i)&lt;=i+5.
 * @author Gregory Morse
 */
public class A179352 extends BandedPermutation {

  /** Construct the sequence. */
  public A179352() {
    super(8, 5);
    skip(1);
    setOffset(1);
  }
}
