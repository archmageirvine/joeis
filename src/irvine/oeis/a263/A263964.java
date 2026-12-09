package irvine.oeis.a263;

import irvine.oeis.GridDisplacementTable;

/**
 * A263964 T(n,k)=Number of (n+1)X(k+1) arrays of permutations of 0..(n+1)*(k+1)-1 with each element having index change (+-,+-) 0,0 1,1 or 1,2.
 * @author Gregory Morse
 */
public class A263964 extends GridDisplacementTable {

  /** Construct the sequence. */
  public A263964() {
    super(1, 1, 1, new int[] {-1, -2}, new int[] {-1, -1}, new int[] {-1, 1}, new int[] {-1, 2}, new int[] {0, 0}, new int[] {1, -2}, new int[] {1, -1}, new int[] {1, 1}, new int[] {1, 2});
  }
}
