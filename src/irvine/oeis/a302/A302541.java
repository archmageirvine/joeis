package irvine.oeis.a302;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A302541 The simple continued fraction for 1/0.45359237 (approximately 2.20462262), which is the number of pounds per kilogram.
 * @author Georg Fischer, Gregory Morse
 */
public class A302541 extends FiniteSequence {

  /** Construct the sequence. */
  public A302541() {
    super(0, FINITE, new Z[0]);
    int a = 100000000;
    int b = 45359237;
    while (b != 0) {
      add(Z.valueOf(a / b));
      final int r = a % b;
      a = b;
      b = r;
    }
  }
}
