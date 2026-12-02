package irvine.oeis.a179;

import irvine.oeis.BandedPermutation;

/**
 * A179346 Number of permutations of 1..n with i-7&lt;=p(i)&lt;=i+4.
 * @author Gregory Morse
 */
public class A179346 extends BandedPermutation {

  /** Construct the sequence. */
  public A179346() {
    super(7, 4);
    skip(1);
    setOffset(1);
  }
}
