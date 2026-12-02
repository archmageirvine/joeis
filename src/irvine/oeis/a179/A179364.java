package irvine.oeis.a179;

import irvine.oeis.BandedPermutation;

/**
 * A179364 Number of permutations of 1..n with i-10&lt;=p(i)&lt;=i+4.
 * @author Gregory Morse
 */
public class A179364 extends BandedPermutation {

  /** Construct the sequence. */
  public A179364() {
    super(10, 4);
    skip(1);
    setOffset(1);
  }
}
