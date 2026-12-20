package irvine.oeis.a256;

import irvine.oeis.LambdaSequence;
import irvine.oeis.NarcissisticBaseSequence;

/**
 * A256459 Least number that is a multiple-digit narcissistic number in exactly n bases.
 * @author Gregory Morse
 */
public class A256459 extends LambdaSequence {

  /** Construct the sequence. */
  public A256459() {
    super(1, n -> new NarcissisticBaseSequence(Math.toIntExact(n)).next());
  }
}
