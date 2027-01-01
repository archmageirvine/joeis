package irvine.oeis.a126;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A126308 Delete '10'-substrings in the binary expansion of n.
 * @author Gregory Morse
 */
public class A126308 extends LambdaSequence {

  /** Construct the sequence. */
  public A126308() {
    super(0, n -> {
      final String s = Long.toBinaryString(n).replace("10", "");
      return s.isEmpty() ? Z.ZERO : new Z(s, 2);
    });
  }
}
