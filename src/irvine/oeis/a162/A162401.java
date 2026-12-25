package irvine.oeis.a162;

import irvine.math.BinarySubwords;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A162401 a(n) is the largest integer whose square, when represented in binary, is a substring within the binary representation of n.
 * @author Gregory Morse
 */
public class A162401 extends LambdaSequence {

  /** Construct the sequence. */
  public A162401() {
    super(1, n -> BinarySubwords.values(Long.toBinaryString(n)).descendingSet().stream()
      .filter(Z::isSquare).findFirst().orElse(Z.ZERO).sqrt());
  }
}
