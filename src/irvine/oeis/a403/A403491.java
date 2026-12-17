package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a077.A077939;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A403491 Exponent of the highest power of 2 dividing A077939(n-1).
 * @author Gregory Morse
 */
public class A403491 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A403491() {
    super(1, new A077939(), k -> Functions.VALUATION.z(k, Z.TWO));
  }
}
