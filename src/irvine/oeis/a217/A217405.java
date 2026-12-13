package irvine.oeis.a217;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A217405 2-adic valuation of A217404.
 * @author Gregory Morse
 */
public class A217405 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A217405() {
    super(new A217404(), k -> Z.valueOf(k.getLowestSetBit()));
  }
}
