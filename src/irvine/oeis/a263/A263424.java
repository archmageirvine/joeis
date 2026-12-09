package irvine.oeis.a263;

import irvine.oeis.GridDisplacementTable;

/**
 * A263424 T(n,k)=Number of nXk arrays of permutations of 0..n*k-1 with each element moved a city block distance of 0 or 2.
 * @author Gregory Morse
 */
public class A263424 extends GridDisplacementTable {

  /** Construct the sequence. */
  public A263424() {
    super(1, 0, 0, new int[] {-2, 0}, new int[] {-1, -1}, new int[] {-1, 1}, new int[] {0, -2}, new int[] {0, 0}, new int[] {0, 2}, new int[] {1, -1}, new int[] {1, 1}, new int[] {2, 0});
  }
}
