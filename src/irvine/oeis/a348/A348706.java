package irvine.oeis.a348;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A348706 Delete all 0's from ternary expansion of n.
 * @author Gregory Morse
 */
public class A348706 extends LambdaSequence {

  /** Construct the sequence. */
  public A348706() {
    super(1, n -> {
      final String s = Long.toString(n, 3).replace("0", "");
      return s.isEmpty() ? Z.ZERO : new Z(s, 3);
    });
  }
}
