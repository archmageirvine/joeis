package irvine.oeis.a179;

import irvine.oeis.BandedPermutation;

/**
 * A179359 Number of permutations of 1..n with i-9&lt;=p(i)&lt;=i+6.
 * @author Gregory Morse
 */
public class A179359 extends BandedPermutation {

  /** Construct the sequence. */
  public A179359() {
    super(9, 6);
    skip(1);
    setOffset(1);
  }
}
