package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a001.A001608;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A403484 Exponent of the highest power of 2 dividing the n-th Perrin number A001608(n).
 * @author Gregory Morse
 */
public class A403484 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A403484() {
    super(2, new A001608().skip(2), k -> Functions.VALUATION.z(k, Z.TWO));
  }
}
