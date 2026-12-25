package irvine.oeis.a302;

import irvine.math.BinarySubwords;
import irvine.oeis.LambdaSequence;

/**
 * A302395 a(n) is the number of ways of writing the binary expansion of n as a concatenation of distinct nonempty substrings.
 * @author Gregory Morse
 */
public class A302395 extends LambdaSequence {

  /** Construct the sequence. */
  public A302395() {
    super(0, n -> BinarySubwords.distinctCuts(Long.toBinaryString(n)));
  }
}
