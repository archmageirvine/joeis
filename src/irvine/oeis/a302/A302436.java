package irvine.oeis.a302;

import irvine.math.BinarySubwords;
import irvine.oeis.LambdaSequence;

/**
 * A302436 a(n) is the number of ways of writing the binary expansion of n as a concatenation of nonempty substrings with Hamming weight at most 1.
 * @author Gregory Morse
 */
public class A302436 extends LambdaSequence {

  /** Construct the sequence. */
  public A302436() {
    super(0, n -> BinarySubwords.cuts(Long.toBinaryString(n), s -> s.chars().filter(c -> c == '1').count() <= 1));
  }
}
