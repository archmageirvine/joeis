package irvine.oeis.a291;

import irvine.oeis.LambdaSequence;
import irvine.oeis.partition.SkewTableauCounts;

/**
 * A291871 Number of standard Young tableaux of skew shape (3*n^(2*n), 2*n^n)/(n^n).
 * @author Gregory Morse
 */
public class A291871 extends LambdaSequence {

  /** Construct the sequence. */
  public A291871() {
    super(0, n -> SkewTableauCounts.twoWidths(Math.toIntExact(n)));
  }
}
