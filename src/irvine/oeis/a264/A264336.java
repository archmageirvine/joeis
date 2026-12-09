package irvine.oeis.a264;

import irvine.oeis.GridDisplacementTable;

/**
 * A264336 T(n,k)=Number of (n+1)X(k+1) arrays of permutations of 0..(n+1)*(k+1)-1 with each element having directed index change -1,1 1,0 1,-1 or 0,-1.
 * @author Gregory Morse
 */
public class A264336 extends GridDisplacementTable {

  /** Construct the sequence. */
  public A264336() {
    super(1, 1, 1, new int[] {-1, 1}, new int[] {0, -1}, new int[] {1, -1}, new int[] {1, 0});
  }
}
