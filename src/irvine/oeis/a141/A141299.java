package irvine.oeis.a141;

import irvine.math.BinarySubwords;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A141299 a(n) = number (with repetition) of (not necessarily distinct) substrings in the binary representation of n that each occur multiple times.
 * @author Gregory Morse
 */
public class A141299 extends LambdaSequence {

  /** Construct the sequence. */
  public A141299() {
    super(1, n -> Z.valueOf(BinarySubwords.occurrences(Long.toBinaryString(n)).values().stream()
      .filter(c -> c > 1).mapToLong(Integer::longValue).sum()));
  }
}
