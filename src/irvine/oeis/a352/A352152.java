package irvine.oeis.a352;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A352152 Reverse each run of consecutive nonzero digits in the decimal expansion of n.
 * @author Gregory Morse
 */
public class A352152 extends LambdaSequence {

  /** Construct the sequence. */
  public A352152() {
    super(0, n -> {
      final String[] parts = n.toString().split("0", -1);
      for (int k = 0; k < parts.length; ++k) {
        parts[k] = new StringBuilder(parts[k]).reverse().toString();
      }
      return new Z(String.join("0", parts));
    });
  }
}
