package irvine.oeis.a089;

import irvine.math.function.Functions;
import irvine.oeis.transform.BinomialTransformTerms;
import irvine.oeis.triangle.LambdaArray;

/**
 * A089900 Square array, read by antidiagonals, where the n-th row is the n-th binomial transform of the factorials, starting with row 0: {1!,2!,3!,...}.
 * starting with row 0: {1!,2!,3!,...}.
 * @author Gregory Morse
 */
public class A089900 extends LambdaArray {

  /** Construct the sequence. */
  public A089900() {
    super(0, (n, k) -> BinomialTransformTerms.weighted(k, n, j -> Functions.FACTORIAL.z(j + 1)));
  }
}
