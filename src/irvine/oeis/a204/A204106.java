package irvine.oeis.a204;

import irvine.oeis.DiagonalColorArray;
import irvine.oeis.triangle.LambdaArray;

/**
 * A204106 T(n,k)=Number of (n+1)X(k+1) 0..2 arrays with column and row pair sums b(i,j)=a(i,j)+a(i,j-1) and c(i,j)=a(i,j)+a(i-1,j) such that b(i,j)*b(i-1,j)-c(i,j)*c(i,j-1) is nonzero.
 * @author Gregory Morse
 */
public class A204106 extends LambdaArray {

  /** Construct the sequence. */
  public A204106() {
    this(new DiagonalColorArray());
  }

  private A204106(final DiagonalColorArray counts) {
    super(1, 1, 1, -1, (n, k) -> counts.get(n + 1, k + 1));
  }
}
