package irvine.oeis.a271;

import irvine.oeis.triangle.TriangularGridPermutations;

/**
 * A271969 T(n,k)=Number of ways to move elements of an nXnXn triangular array to themselves or a neighbor, with no more than k-1 2-cycles.
 * @author Gregory Morse
 */
public class A271969 extends TriangularGridPermutations {

  /** Construct the sequence. */
  public A271969() {
    super(Rule.TRANSPOSITIONS);
  }
}
