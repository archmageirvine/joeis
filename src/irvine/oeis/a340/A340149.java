package irvine.oeis.a340;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a003.A003961;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A340149 Odd part of A340147: a(n) = A000265(A247074(A003961(n))).
 * @author Gregory Morse
 */
public class A340149 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A340149() {
    super(1, new A003961(), k -> {
      Z t = Functions.PHI.z(k);
      for (final Z p : Jaguar.factor(k).toZArray()) {
        t = t.divide(p.subtract(1).gcd(k.subtract(1)));
      }
      return t.makeOdd();
    });
  }
}
