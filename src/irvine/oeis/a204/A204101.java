package irvine.oeis.a204;

import irvine.oeis.DiagonalColorArray;
import irvine.oeis.LambdaSequence;

/**
 * A204101 Number of (n+1)X(n+1) 0..2 arrays with column and row pair sums b(i,j)=a(i,j)+a(i,j-1) and c(i,j)=a(i,j)+a(i-1,j) such that b(i,j)*b(i-1,j)-c(i,j)*c(i,j-1) is nonzero.
 * @author Gregory Morse
 */
public class A204101 extends LambdaSequence {

  /** Construct the sequence. */
  public A204101() {
    this(new DiagonalColorArray());
  }

  private A204101(final DiagonalColorArray counts) {
    super(1, n -> counts.get(Math.toIntExact(n + 1), Math.toIntExact(n + 1)));
  }
}
