package irvine.oeis.a215;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A215025 Decimal equivalent of binary number in A215023.
 * @author Gregory Morse
 */
public class A215025 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A215025() {
    super(0, new A215023(), n -> new Z(n.toString(), 2));
  }
}
