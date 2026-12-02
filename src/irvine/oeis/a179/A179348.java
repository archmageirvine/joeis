package irvine.oeis.a179;

import irvine.oeis.BandedPermutation;

/**
 * A179348 Number of permutations of 1..n with i-7&lt;=p(i)&lt;=i+6.
 * @author Gregory Morse
 */
public class A179348 extends BandedPermutation {

  /** Construct the sequence. */
  public A179348() {
    super(7, 6);
    skip(1);
    setOffset(1);
  }
}
