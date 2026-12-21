package irvine.oeis.a278;

import irvine.oeis.LambdaSequence;
import irvine.oeis.partition.SkewTableauCounts;

/**
 * A278289 Number of standard Young tableaux of skew shape (2n-1,2n-2,...,2,1)/(n-1,n-2,..,2,1).
 * @author Gregory Morse
 */
public class A278289 extends LambdaSequence {

  /** Construct the sequence. */
  public A278289() {
    super(0, n -> SkewTableauCounts.nestedStaircases(Math.toIntExact(n)));
  }
}
