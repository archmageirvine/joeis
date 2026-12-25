package irvine.oeis.a302;

import irvine.math.BinarySubwords;
import irvine.oeis.LambdaSequence;

/**
 * A302437 a(n) is the number of ways of writing the binary expansion of n as a concatenation of nonempty substrings with Hamming weight at most 2.
 * @author Gregory Morse
 */
public class A302437 extends LambdaSequence {

  /** Construct the sequence. */
  public A302437() {
    super(0, n -> BinarySubwords.cuts(Long.toBinaryString(n), s -> s.chars().filter(c -> c == '1').count() <= 2));
  }
}
