package irvine.oeis.a213;

import irvine.math.partition.PrefixCountWords;
import irvine.oeis.LambdaSequence;

/**
 * A213295 Number of n-length words w over 7-ary alphabet such that for every prefix z of w we have #(z,a_i) = 0 or #(z,a_i) &gt;= #(z,a_j) for all j&gt;i and #(z,a_i) counts the occurrences of the i-th letter in z.
 * @author Gregory Morse
 */
public class A213295 extends LambdaSequence {

  /** Construct the sequence. */
  public A213295() {
    super(0, n -> PrefixCountWords.unrestricted(Math.toIntExact(n), 7));
  }
}
