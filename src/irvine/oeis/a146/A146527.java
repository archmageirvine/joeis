package irvine.oeis.a146;

import irvine.math.BinarySubwords;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A146527 a(n) = number of distinct composites, when each is represented in binary, that occur as substrings within the binary representation of n.
 * @author Gregory Morse
 */
public class A146527 extends LambdaSequence {

  /** Construct the sequence. */
  public A146527() {
    super(1, n -> Z.valueOf(BinarySubwords.values(Long.toBinaryString(n)).tailSet(Z.TWO).stream()
      .filter(k -> !k.isProbablePrime()).count()));
  }
}
