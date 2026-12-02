package irvine.oeis.a179;

import irvine.oeis.BandedPermutation;

/**
 * A179356 Number of permutations of 1..n with i-9&lt;=p(i)&lt;=i+3.
 * @author Gregory Morse
 */
public class A179356 extends BandedPermutation {

  /** Construct the sequence. */
  public A179356() {
    super(9, 3);
    skip(1);
    setOffset(1);
  }
}
