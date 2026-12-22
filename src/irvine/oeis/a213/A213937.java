package irvine.oeis.a213;

import irvine.oeis.recur.EarlierTermRecurrence;

/**
 * A213937 Row sums a(n) of triangle A213936: number of representative necklaces with n beads (C_N symmetry) corresponding to all color signatures given by the partitions [1^n], [2,1^(n-2)], ..., [n-1,1], [n].
 * @author Gregory Morse
 */
public class A213937 extends EarlierTermRecurrence {

  /** Construct the sequence. */
  public A213937() {
    super(1, new long[] {1}, (n, a) -> a.apply(n - 1).subtract(1).multiply(n - 1).add(2));
  }
}
