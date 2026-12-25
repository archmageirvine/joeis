package irvine.oeis.a165;

import irvine.math.BinarySubwords;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A165818 Largest integer coprime to n whose binary representation is a substring of the binary representation of n.
 * @author Gregory Morse
 */
public class A165818 extends LambdaSequence {

  /** Construct the sequence. */
  public A165818() {
    super(1, n -> BinarySubwords.values(Long.toBinaryString(n)).descendingSet().stream()
      .filter(k -> k.gcd(Z.valueOf(n)).isOne()).findFirst().orElse(Z.ONE));
  }
}
