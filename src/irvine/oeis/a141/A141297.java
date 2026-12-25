package irvine.oeis.a141;

import irvine.math.BinarySubwords;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A141297 a(n) = number of distinct (nonempty) substrings in the binary representation of n.
 * @author Gregory Morse
 */
public class A141297 extends LambdaSequence {

  /** Construct the sequence. */
  public A141297() {
    super(1, n -> Z.valueOf(BinarySubwords.occurrences(Long.toBinaryString(n)).size()));
  }
}
