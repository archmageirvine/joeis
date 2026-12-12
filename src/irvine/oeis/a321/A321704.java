package irvine.oeis.a321;

import irvine.math.partition.PrefixCountWords;
import irvine.oeis.LambdaSequence;

/**
 * A321704 Number of words w of length n over an n-ary alphabet such that for every prefix z of w we have #(z,a_i) = 0 or #(z,a_i) &gt;= #(z,a_j) for all j&gt;i and #(z,a_i) counts the occurrences of the i-th letter in z.
 * @author Gregory Morse
 */
public class A321704 extends LambdaSequence {

  /** Construct the sequence. */
  public A321704() {
    super(0, n -> PrefixCountWords.unrestricted(Math.toIntExact(n), Math.toIntExact(n)));
  }
}
