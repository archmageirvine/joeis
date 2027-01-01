package irvine.oeis.a302;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A302291 a(n) is the period of the binary expansion of n.
 * @author Gregory Morse
 */
public class A302291 extends LambdaSequence {

  /** Construct the sequence. */
  public A302291() {
    super(0, n -> {
      final String s = Long.toBinaryString(n);
      return Z.valueOf((s + s).indexOf(s, 1));
    });
  }
}
