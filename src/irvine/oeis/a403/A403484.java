package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a001.A001608;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A403484 allocated for Amiram Eldar.
 * @author Gregory Morse
 */
public class A403484 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A403484() {
    super(2, new A001608().skip(2), k -> Functions.VALUATION.z(k, Z.TWO));
  }
}
