package irvine.oeis.a152;

import java.util.NavigableSet;

import irvine.math.BinarySubwords;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A152221 a(n) = the largest integer k where the binary representations of both k and of k+1 occur as substrings in the binary representation of n. a(n) = 0 if n = 2^m -1, for m = any positive integer.
 * @author Gregory Morse
 */
public class A152221 extends LambdaSequence {

  /** Construct the sequence. */
  public A152221() {
    super(1, A152221::compute);
  }

  private static Z compute(final long n) {
    final NavigableSet<Z> values = BinarySubwords.values(Long.toBinaryString(n));
    return values.descendingSet().stream().filter(k -> values.contains(k.add(1))).findFirst().orElse(Z.ZERO);
  }
}
