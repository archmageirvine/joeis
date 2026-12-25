package irvine.oeis.a141;

import irvine.math.BinarySubwords;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A141298 a(n) = number of distinct substrings in the binary representation of n that each occur multiple times.
 * @author Gregory Morse
 */
public class A141298 extends LambdaSequence {

  /** Construct the sequence. */
  public A141298() {
    super(1, n -> Z.valueOf(BinarySubwords.occurrences(Long.toBinaryString(n)).values().stream().filter(c -> c > 1).count()));
  }
}
