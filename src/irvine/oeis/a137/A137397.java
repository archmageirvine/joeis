package irvine.oeis.a137;

import irvine.math.BinarySubwords;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A137397 Number of distinct palindromic subwords in the binary representation of n.
 * @author Gregory Morse
 */
public class A137397 extends LambdaSequence {

  /** Construct the sequence. */
  public A137397() {
    super(0, n -> Z.valueOf(1 + BinarySubwords.occurrences(Long.toBinaryString(n)).keySet().stream()
      .filter(s -> s.contentEquals(new StringBuilder(s).reverse())).count()));
  }
}
