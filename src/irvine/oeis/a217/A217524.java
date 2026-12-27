package irvine.oeis.a217;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a361.A361072;

/**
 * A217524 a(n) = A361072(n)/n!^3.
 * @author Georg Fischer, Gregory Morse
 */
public class A217524 extends FiniteSequence {

  /** Construct the sequence. */
  public A217524() {
    super(0, FINITE, new Z[0]);
    final A361072 assembly = new A361072();
    add(Z.ZERO);
    for (int n = 1; ; ++n) {
      final Z[] qr = assembly.next().divideAndRemainder(Functions.FACTORIAL.z(n).pow(3));
      if (!qr[1].isZero()) {
        break;
      }
      add(qr[0]);
    }
  }
}
