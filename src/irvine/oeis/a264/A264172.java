package irvine.oeis.a264;

import irvine.oeis.GridDisplacementTable;

/**
 * A264172 T(n,k)=Number of (n+1)X(k+1) arrays of permutations of 0..(n+1)*(k+1)-1 with each element having directed index change 0,0 0,1 1,0 -2,-1 or -1,-2.
 * @author Gregory Morse
 */
public class A264172 extends GridDisplacementTable {

  /** Construct the sequence. */
  public A264172() {
    super(1, 1, 1, new int[] {-2, -1}, new int[] {-1, -2}, new int[] {0, 0}, new int[] {0, 1}, new int[] {1, 0});
  }
}
