package irvine.oeis.a213;

import irvine.math.partition.PrefixCountWords;
import irvine.oeis.LambdaSequence;

/**
 * A213868 Number of words w where each letter of the n-ary alphabet occurs 8 times and for every prefix z of w we have #(z,a_i) = 0 or #(z,a_i) &gt;= #(z,a_j) for all j&gt;i and #(z,a_i) counts the occurrences of the i-th letter in z.
 * @author Gregory Morse
 */
public class A213868 extends LambdaSequence {

  /** Construct the sequence. */
  public A213868() {
    super(0, n -> PrefixCountWords.balanced(8, Math.toIntExact(n)));
  }
}
