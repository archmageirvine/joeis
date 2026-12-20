package irvine.oeis.a339;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A339541 a(n) = n + sod(n, sod(n, 10)), where sod(n,b) is the sum of base-b digits of n.
 * @author Gregory Morse
 */
public class A339541 extends LambdaSequence {

  static long step(final long n) {
    final long base = Functions.DIGIT_SUM.l(n);
    return Math.addExact(n, base == 1 ? n : Functions.DIGIT_SUM.l(base, n));
  }

  /** Construct the sequence. */
  public A339541() {
    super(1, n -> Z.valueOf(step(n)));
  }
}
