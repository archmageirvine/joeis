package irvine.oeis.a217;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A217290 Integers n such that 2*cos(2*Pi/n) is an integer.
 * @author Georg Fischer, Gregory Morse
 */
public class A217290 extends FiniteSequence {

  /** Construct the sequence. */
  public A217290() {
    super(0, FINITE, new Z[0]);
    // The primitive roots of unity of degree at most two have orders dividing 12.
    for (int k = -12; k <= 12; ++k) {
      if (k != 0 && Functions.PHI.i(Math.abs(k)) <= 2) {
        add(Z.valueOf(k));
      }
    }
  }
}
