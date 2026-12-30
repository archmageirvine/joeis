package irvine.oeis.a242;

import irvine.oeis.triangle.LambdaTriangle;

/**
 * A242093 Number A(n,k) of inequivalent n X k binary matrices, where equivalence means permutations of rows or columns or the symbol set; square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A242093 extends LambdaTriangle {

  /** Construct the sequence. */
  public A242093() {
    super(0, (n, k) -> A242095.count(k, n - k, 2));
  }
}
