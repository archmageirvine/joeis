package irvine.oeis.a089;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A089386 Smallest number with digital product = 10^n.
 * @author Gregory Morse
 */
public class A089386 extends LambdaSequence {

  /** Construct the sequence. */
  public A089386() {
    super(0, n -> {
      final int k = Math.toIntExact(n);
      final String leading = k % 3 == 0 ? "" : k % 3 == 1 ? "2" : "4";
      return k == 0 ? Z.ONE : new Z(leading + "5".repeat(k) + "8".repeat(k / 3));
    });
  }
}
