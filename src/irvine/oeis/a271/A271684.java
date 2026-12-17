package irvine.oeis.a271;

import irvine.oeis.triangle.TriangularGridPermutations;

/**
 * A271684 T(n,k)=Number of ways to move elements of an nXnXn triangular array to themselves or a neighbor, with no more than k-1 elements moved to themselves.
 * @author Gregory Morse
 */
public class A271684 extends TriangularGridPermutations {

  /** Construct the sequence. */
  public A271684() {
    super(Rule.FIXED_POINTS);
  }
}
