package irvine.oeis.a365;

import irvine.math.z.Z;
import irvine.oeis.a163.A163511;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A365805 a(n) = largest exponent m for which a representation of the form A163511(n) = k^m exists (for some k). a(0) = 0 by convention.
 * a(0) = 0 by convention.
 * @author Gregory Morse
 */
public class A365805 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A365805() {
    super(0, new A163511(), v -> {
      if (v.isOne()) {
        return Z.ZERO;
      }
      return v.isPower() == null ? Z.ONE : Z.valueOf(v.auxiliary());
    });
  }
}
