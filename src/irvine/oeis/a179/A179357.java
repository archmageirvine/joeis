package irvine.oeis.a179;

import irvine.oeis.BandedPermutation;

/**
 * A179357 Number of permutations of 1..n with i-9&lt;=p(i)&lt;=i+4.
 * @author Gregory Morse
 */
public class A179357 extends BandedPermutation {

  /** Construct the sequence. */
  public A179357() {
    super(9, 4);
    skip(1);
    setOffset(1);
  }
}
