package irvine.oeis.a293;

import irvine.oeis.triangle.LambdaTable;

/**
 * A293109 Number T(n,k) of multisets of nonempty words with a total of n letters over k-ary alphabet containing the k-th letter such that within each prefix of a word every letter of the alphabet is at least as frequent as the subsequent alphabet letter; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A293109 extends LambdaTable {

  private A293109(final A293108 table) {
    super(0, 0, n -> new Integer[] {0, n}, (n, k) -> k == 0 ? table.matrixElement(n, 0)
      : table.matrixElement(n, k).subtract(table.matrixElement(n, k - 1)));
  }

  /** Construct the sequence. */
  public A293109() {
    this(new A293108());
  }
}
