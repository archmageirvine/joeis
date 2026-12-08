package irvine.oeis.a299;

import irvine.math.z.Z;
import irvine.oeis.a160.A160120;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A299776 a(n) = 1 + 4*(A160120(n) - 1)/3.
 * @author Gregory Morse
 */
public class A299776 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A299776() {
    super(new A160120(), (n, v) -> n == 0 ? Z.ZERO : v.subtract(1).multiply(4).divide(3).add(1));
  }
}
