package irvine.oeis.a141;

import irvine.math.BinarySubwords;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A141300 a(n) = number of distinct (nonempty) substrings in the binary representation of n that each occur exactly once.
 * @author Gregory Morse
 */
public class A141300 extends LambdaSequence {

  /** Construct the sequence. */
  public A141300() {
    super(1, n -> Z.valueOf(BinarySubwords.occurrences(Long.toBinaryString(n)).values().stream().filter(c -> c == 1).count()));
  }
}
