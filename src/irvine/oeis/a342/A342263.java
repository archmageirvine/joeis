package irvine.oeis.a342;

import irvine.math.BinarySubwords;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A342263 a(n) is the length of the longest substring appearing twice (possibly with overlap) in the binary expansion of n.
 * @author Gregory Morse
 */
public class A342263 extends LambdaSequence {

  /** Construct the sequence. */
  public A342263() {
    super(0, n -> Z.valueOf(BinarySubwords.occurrences(Long.toBinaryString(n)).entrySet().stream()
      .filter(e -> e.getValue() > 1).mapToInt(e -> e.getKey().length()).max().orElse(0)));
  }
}
