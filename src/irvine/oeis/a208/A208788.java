package irvine.oeis.a208;

import irvine.oeis.GridColorPartitions;

/**
 * A208788 T(n,k)=Number of nXk nonnegative integer arrays with new values 0 upwards introduced in row major order and no element equal to any antidiagonal neighbor (colorings ignoring permutations of colors).
 * @author Gregory Morse
 */
public class A208788 extends GridColorPartitions {

  /** Construct the sequence. */
  public A208788() {
    super(new int[][] {{1, -1}});
  }
}
