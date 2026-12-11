package irvine.oeis.a236;

import irvine.math.z.Z;
import irvine.oeis.a234.A234742;
import irvine.oeis.transform.IndexedExpressionSequence;

/**
 * A236379 How much n increases when it is remultiplied from GF(2)[X] to Z: a(n) = A234742(n) - n.
 * @author Gregory Morse
 */
public class A236379 extends IndexedExpressionSequence {

  /** Construct the sequence. */
  public A236379() {
    super(0, (n, s) -> s[0].a(n).subtract(Z.valueOf(n)),
      source(0, new A234742()));
  }
}
