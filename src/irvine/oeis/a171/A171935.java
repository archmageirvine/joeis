package irvine.oeis.a171;

import irvine.math.function.Functions;
import irvine.math.z.InverseEuler;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A171935 Forward van Eck transform of A000010.
 * @author Gregory Morse
 */
public class A171935 extends LambdaSequence {

  /** Construct the sequence. */
  public A171935() {
    super(1, n -> {
      final Z next = InverseEuler.inversePhi(Functions.PHI.z(n)).higher(Z.valueOf(n));
      return next == null ? Z.ZERO : next.subtract(n);
    });
  }
}
