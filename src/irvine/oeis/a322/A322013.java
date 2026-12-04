package irvine.oeis.a322;

import irvine.oeis.UniformMultisetWordSequence;
import irvine.oeis.UniformMultisetWordSequence.Layout;

/**
 * A322013 Square array A(n,k), n &gt;= 1, k &gt;= 1, read by antidiagonals, where A(n,k) is the number of permutations of n copies of 1..k introduced in order 1..k with no element equal to another within a distance of 1.
 * permutations of n copies of 1..k introduced in order 1..k with no element equal to another within a distance of
 * 1.
 * @author Gregory Morse
 */
public class A322013 extends UniformMultisetWordSequence {

  /** Construct the sequence. */
  public A322013() {
    super(1, Layout.ANTIDIAGONAL, 0, false);
  }
}
