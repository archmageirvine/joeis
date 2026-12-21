package irvine.oeis.a319;

import irvine.oeis.a292.A292712;
import irvine.oeis.triangle.LambdaTable;

/**
 * A319495 Number T(n,k) of multisets of nonempty words with a total of n letters over k-ary alphabet such that for k&gt;0 the k-th letter occurs at least once and within each word every letter of the alphabet is at least as frequent as the subsequent alphabet letter; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A319495 extends LambdaTable {

  private A319495(final A292712 table) {
    super(0, 0, n -> new Integer[] {0, n}, (n, k) -> k == 0 ? table.matrixElement(n, 0)
      : table.matrixElement(n, k).subtract(table.matrixElement(n, k - 1)));
  }

  /** Construct the sequence. */
  public A319495() {
    this(new A292712());
  }
}
