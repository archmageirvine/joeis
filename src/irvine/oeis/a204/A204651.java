package irvine.oeis.a204;

import irvine.oeis.BinaryPairSumArray;
import irvine.oeis.triangle.LambdaArray;

/**
 * A204651 T(n,k)=Number of (n+1)X(k+1) 0..1 arrays with column and row pair sums b(i,j)=a(i,j)+a(i,j-1) and c(i,j)=a(i,j)+a(i-1,j) nondecreasing in column and row directions, respectively.
 * @author Gregory Morse
 */
public class A204651 extends LambdaArray {

  /** Construct the sequence. */
  public A204651() {
    this(new BinaryPairSumArray());
  }

  private A204651(final BinaryPairSumArray counts) {
    super(1, 1, 1, -1, (n, k) -> counts.get(n + 1, k + 1));
  }
}
