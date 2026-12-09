package irvine.oeis.a369;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a005.A005940;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A369456 a(n) = A083345(A005940(1+n)), where A083345(n) = (n'/gcd(n,n')), n' means the arithmetic derivative of n (A003415), and A005940 is the Doudna-sequence.
 * (A003415), and A005940 is the Doudna-sequence.
 * @author Gregory Morse
 */
public class A369456 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A369456() {
    super(0, new A005940(), v -> {
      final Z d = Functions.ARD.z(v);
      return d.divide(v.gcd(d));
    });
  }
}
