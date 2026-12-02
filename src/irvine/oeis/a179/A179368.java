package irvine.oeis.a179;

import irvine.oeis.BandedPermutation;

/**
 * A179368 Number of permutations of 1..n with i-10&lt;=p(i)&lt;=i+8.
 * @author Gregory Morse
 */
public class A179368 extends BandedPermutation {

  /** Construct the sequence. */
  public A179368() {
    super(10, 8);
    skip(1);
    setOffset(1);
  }
}
