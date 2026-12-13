package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a000.A000931;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A403485 allocated for Amiram Eldar.
 * @author Gregory Morse
 */
public class A403485 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A403485() {
    super(0, new A000931().skip(5), k -> Functions.VALUATION.z(k, Z.TWO));
  }
}
