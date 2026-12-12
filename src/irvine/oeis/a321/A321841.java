package irvine.oeis.a321;

import irvine.math.partition.PrefixCountWords;
import irvine.oeis.LambdaSequence;

/**
 * A321841 Number of words w of length n such that each letter of the quinary alphabet is used at least once and for every prefix z of w we have #(z,a_i) = 0 or #(z,a_i) &gt;= #(z,a_j) for all j&gt;i and #(z,a_i) counts the occurrences of the i-th letter in z.
 * @author Gregory Morse
 */
public class A321841 extends LambdaSequence {

  /** Construct the sequence. */
  public A321841() {
    super(5, n -> PrefixCountWords.surjective(Math.toIntExact(n), 5));
  }
}
