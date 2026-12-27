package irvine.oeis.a337;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a003.A003961;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A337338 Numerator of (1+sigma(s)) / ((s+1)/2), where s is the square of n prime-shifted once (s = A003961(n)^2 = A003961(n^2)).
 * @author Gregory Morse
 */
public class A337338 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A337338() {
    super(1, new A003961(), k -> {
      final Z s = k.square();
      final Z t = Functions.SIGMA1.z(s).add(1);
      return t.divide(t.gcd(s.add(1).divide2()));
    });
  }
}
