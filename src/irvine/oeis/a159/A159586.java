package irvine.oeis.a159;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A159586 a(n) is the smallest number not yet used such that n*a(n) is a square, but n != a(n).
 * @author Gregory Morse
 */
public class A159586 extends LambdaSequence {

  /** Construct the sequence. */
  public A159586() {
    super(1, n -> {
      final long core = Functions.CORE.l(n);
      final long root = Functions.SQRT.l(n / core);
      return Z.valueOf(root + ((root & 1) == 0 ? -1 : 1)).square().multiply(core);
    });
  }
}
