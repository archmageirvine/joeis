package irvine.oeis.a361;

import irvine.math.function.Functions;
import irvine.oeis.transform.BinomialTransformTerms;
import irvine.oeis.triangle.LambdaArray;

/**
 * A361781 A(n,k) is the n-th term of the k-th inverse binomial transform of the Bell numbers (A000110); square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals.
 * array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A361781 extends LambdaArray {

  /** Construct the sequence. */
  public A361781() {
    super(0, (n, k) -> BinomialTransformTerms.weighted(n, -k, Functions.BELL::z));
  }
}
