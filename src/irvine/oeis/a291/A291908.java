package irvine.oeis.a291;

import irvine.oeis.LambdaSequence;
import irvine.oeis.partition.SkewTableauCounts;

/**
 * A291908 Number of standard Young tableaux of skew shape lambda/mu where lambda is the staircase (4*n-1,4*n-2,...,2,1) and mu is the square n^n.
 * @author Gregory Morse
 */
public class A291908 extends LambdaSequence {

  /** Construct the sequence. */
  public A291908() {
    super(0, n -> SkewTableauCounts.staircaseMinusSquare(Math.toIntExact(n)));
  }
}
