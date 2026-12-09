package irvine.oeis.a308;

import irvine.oeis.BoundedMultinomialSums;
import irvine.oeis.triangle.LambdaArray;

/**
 * A308356 A(n,k) = (1/k!) * Sum_{i_1=1..n} Sum_{i_2=1..n} ... Sum_{i_k=1..n} (-1)^(i_1 + i_2 + ... + i_k) * multinomial(i_1 + i_2 + ... + i_k; i_1, i_2, ..., i_k), square array A(n,k) read by antidiagonals, for n &gt;= 0, k &gt;= 0.
 * multinomial(i_1 + i_2 + ... + i_k; i_1, i_2, ..., i_k), square array A(n,k) read by antidiagonals, for n &gt;= 0,
 * k &gt;= 0.
 * @author Gregory Morse
 */
public class A308356 extends LambdaArray {

  /** Construct the sequence. */
  public A308356() {
    super(0, new BoundedMultinomialSums(1, true, true)::sum);
  }
}
