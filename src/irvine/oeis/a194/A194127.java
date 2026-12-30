package irvine.oeis.a194;

import irvine.math.function.Functions;
import irvine.oeis.triangle.LambdaArray;

/**
 * A194127 Listed by antidiagonals, array A(k,n) = digital root of n-th nonzero centered k-gonal number.
 * @author Gregory Morse
 */
public class A194127 extends LambdaArray {

  /** Construct the sequence. */
  public A194127() {
    super(1, 1, 1, 1, (k, n) -> Functions.DIGIT_SUM_ROOT.z(Functions.TRIANGULAR.z(n - 1).multiply(k + 2L).add(1)));
  }
}
