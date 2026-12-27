package irvine.oeis.a321;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A321714 Numbers k such that lambda(k) = 12.
 * @author Georg Fischer, Gregory Morse
 */
public class A321714 extends FiniteSequence {

  /** Construct the sequence. */
  public A321714() {
    super(1, FINITE, new Z[0]);
    // Every prime power dividing k has Carmichael function dividing 12.
    for (final Z d : Jaguar.factor(16 * 9 * 5 * 7 * 13).divisorsSorted()) {
      if (Functions.CARMICHAEL_LAMBDA.i(d) == 12) {
        add(d);
      }
    }
  }
}
