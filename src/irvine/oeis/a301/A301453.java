package irvine.oeis.a301;

import irvine.math.BinarySubwords;
import irvine.oeis.LambdaSequence;

/**
 * A301453 a(n) is the number of ways of writing the binary expansion of n as a concatenation of nonempty substrings with no two consecutive equal substrings.
 * @author Gregory Morse
 */
public class A301453 extends LambdaSequence {

  /** Construct the sequence. */
  public A301453() {
    super(0, n -> BinarySubwords.unequalConsecutiveCuts(Long.toBinaryString(n)));
  }
}
