package irvine.oeis.a302;

import irvine.math.z.Z;
import irvine.oeis.a223.A223491;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A302776 a(1) = 1; for n&gt;1, a(n) = n/(largest Fermi-Dirac factor of n).
 * @author Gregory Morse
 */
public class A302776 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A302776() {
    super(1, new A223491(), (n, v) -> Z.valueOf(n).divide(v));
  }
}
