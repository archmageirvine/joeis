package irvine.oeis.a179;

import irvine.oeis.BandedPermutation;

/**
 * A179363 Number of permutations of 1..n with i-10&lt;=p(i)&lt;=i+3.
 * @author Gregory Morse
 */
public class A179363 extends BandedPermutation {

  /** Construct the sequence. */
  public A179363() {
    super(10, 3);
    skip(1);
    setOffset(1);
  }
}
