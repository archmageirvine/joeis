package irvine.oeis.a308;

import irvine.oeis.BoundedMultinomialSums;
import irvine.oeis.triangle.LambdaArray;

/**
 * A308322 A(n,k) = Sum_{i_1=0..n} Sum_{i_2=0..n} ... Sum_{i_k=0..n} (-1)^(i_1 + i_2 + ... + i_k) * multinomial(i_1 + i_2 + ... + i_k; i_1, i_2, ..., i_k), square array A(n,k) read by antidiagonals, for n &gt;= 0, k &gt;= 0.
 * + i_2 + ... + i_k; i_1, i_2, ..., i_k), square array A(n,k) read by antidiagonals, for n &gt;= 0, k &gt;= 0.
 * @author Gregory Morse
 */
public class A308322 extends LambdaArray {

  /** Construct the sequence. */
  public A308322() {
    super(0, new BoundedMultinomialSums(0, true, false)::sum);
  }
}
