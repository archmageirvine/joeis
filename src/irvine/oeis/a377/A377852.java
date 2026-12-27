package irvine.oeis.a377;

import irvine.oeis.a378.A378175;

/**
 * A377852 Triangle T(n,k) read by rows in which n-th row lists in increasing order all multiplicative partitions mu of n whose sum is also n (with factors &gt;= 1), encoded as Product_{j in mu} prime(j); n&gt;=1, 1&lt;=k&lt;=A001055(n).
 * @author Gregory Morse
 */
public class A377852 extends A378175 {

  /** Construct the sequence. */
  public A377852() {
    super(true);
  }
}
