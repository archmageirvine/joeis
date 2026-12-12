package irvine.oeis.a213;

import irvine.math.partition.PrefixCountWords;
import irvine.oeis.triangle.LambdaArray;

/**
 * A213275 Number A(n,k) of words w where each letter of the k-ary alphabet occurs n times and for every prefix z of w we have #(z,a_i) = 0 or #(z,a_i) &gt;= #(z,a_j) for all j&gt;i and #(z,a_i) counts the occurrences of the i-th letter in z; square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A213275 extends LambdaArray {

  /** Construct the sequence. */
  public A213275() {
    super(0, PrefixCountWords::balanced);
  }
}
