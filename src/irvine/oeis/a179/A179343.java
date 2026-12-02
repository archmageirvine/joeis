package irvine.oeis.a179;

import irvine.oeis.BandedPermutation;

/**
 * A179343 Number of permutations of 1..n with i-6&lt;=p(i)&lt;=i+5.
 * @author Gregory Morse
 */
public class A179343 extends BandedPermutation {

  /** Construct the sequence. */
  public A179343() {
    super(6, 5);
    skip(1);
    setOffset(1);
  }
}
