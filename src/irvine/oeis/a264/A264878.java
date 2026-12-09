package irvine.oeis.a264;

import irvine.oeis.GridDisplacementTable;

/**
 * A264878 T(n,k)=Number of (n+1)X(k+1) arrays of permutations of 0..(n+1)*(k+1)-1 with each element having directed index change 0,1 0,-1 -2,0 or 1,1.
 * @author Gregory Morse
 */
public class A264878 extends GridDisplacementTable {

  /** Construct the sequence. */
  public A264878() {
    super(1, 1, 1, new int[] {-2, 0}, new int[] {0, -1}, new int[] {0, 1}, new int[] {1, 1});
  }
}
