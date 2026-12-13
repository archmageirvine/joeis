package irvine.oeis.a204;

import irvine.oeis.LambdaSequence;
import irvine.oeis.BinaryPairSumArray;

/**
 * A204643 Number of (n+1)X(n+1) 0..1 arrays with column and row pair sums b(i,j)=a(i,j)+a(i,j-1) and c(i,j)=a(i,j)+a(i-1,j) nondecreasing in column and row directions, respectively.
 * @author Gregory Morse
 */
public class A204643 extends LambdaSequence {

  /** Construct the sequence. */
  public A204643() {
    this(new BinaryPairSumArray());
  }

  private A204643(final BinaryPairSumArray counts) {
    super(1, n -> counts.get(Math.toIntExact(n + 1), Math.toIntExact(n + 1)));
  }
}
