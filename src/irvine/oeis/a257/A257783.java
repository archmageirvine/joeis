package irvine.oeis.a257;

import irvine.math.partition.PrefixCountWords;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A257783 Number T(n,k) of words w of length n such that each letter of the k-ary alphabet is used at least once and for every prefix z of w we have #(z,a_i) = 0 or #(z,a_i) &gt;= #(z,a_j) for all j&gt;i and #(z,a_i) counts the occurrences of the i-th letter in z; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A257783 extends LambdaTriangle {

  /** Construct the sequence. */
  public A257783() {
    super(0, 0, 0, PrefixCountWords::surjective);
  }
}
