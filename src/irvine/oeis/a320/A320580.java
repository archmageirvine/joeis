package irvine.oeis.a320;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A320580 Numbers k such that for any positive integers x,y coprime to k, x^x == y (mod k) iff y^y == x (mod k).
 * @author Georg Fischer, Gregory Morse
 */
public class A320580 extends FiniteSequence {

  /** Construct the sequence. */
  public A320580() {
    super(1, FINITE, new Z[0]);
    // Jianing Song: k divides 131040 and lambda(k) divides k.
    for (final Z d : Jaguar.factor(131040).divisorsSorted()) {
      if (d.mod(Functions.CARMICHAEL_LAMBDA.z(d)).isZero()) {
        add(d);
      }
    }
  }
}
