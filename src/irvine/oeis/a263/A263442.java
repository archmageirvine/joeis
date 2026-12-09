package irvine.oeis.a263;

import irvine.oeis.GridDisplacementTable;

/**
 * A263442 T(n,k)=Number of nXk arrays of permutations of 0..n*k-1 with each element moved a city block distance of 0 or 3.
 * @author Gregory Morse
 */
public class A263442 extends GridDisplacementTable {

  /** Construct the sequence. */
  public A263442() {
    super(1, 0, 0, new int[] {-3, 0}, new int[] {-2, -1}, new int[] {-2, 1}, new int[] {-1, -2}, new int[] {-1, 2}, new int[] {0, -3}, new int[] {0, 0}, new int[] {0, 3}, new int[] {1, -2}, new int[] {1, 2}, new int[] {2, -1}, new int[] {2, 1}, new int[] {3, 0});
  }
}
