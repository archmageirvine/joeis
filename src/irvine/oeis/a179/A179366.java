package irvine.oeis.a179;

import irvine.oeis.BandedPermutation;

/**
 * A179366 Number of permutations of 1..n with i-10&lt;=p(i)&lt;=i+6.
 * @author Gregory Morse
 */
public class A179366 extends BandedPermutation {

  /** Construct the sequence. */
  public A179366() {
    super(10, 6);
    skip(1);
    setOffset(1);
  }
}
