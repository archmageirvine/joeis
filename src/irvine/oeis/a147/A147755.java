package irvine.oeis.a147;

import irvine.math.BinarySubwords;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A147755 a(n) = the largest integer that, when represented in binary, occurs at least twice as a substring in the binary representation of n.
 * @author Gregory Morse
 */
public class A147755 extends LambdaSequence {

  /** Construct the sequence. */
  public A147755() {
    super(3, n -> BinarySubwords.occurrences(Long.toBinaryString(n)).entrySet().stream()
      .filter(e -> e.getValue() > 1 && e.getKey().charAt(0) == '1')
      .map(e -> new Z(e.getKey(), 2)).max(Z::compareTo).orElse(Z.ZERO));
  }
}
