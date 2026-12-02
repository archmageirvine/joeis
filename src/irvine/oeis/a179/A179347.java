package irvine.oeis.a179;

import irvine.oeis.BandedPermutation;

/**
 * A179347 Number of permutations of 1..n with i-7&lt;=p(i)&lt;=i+5.
 * @author Gregory Morse
 */
public class A179347 extends BandedPermutation {

  /** Construct the sequence. */
  public A179347() {
    super(7, 5);
    skip(1);
    setOffset(1);
  }
}
