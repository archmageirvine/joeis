package irvine.oeis.a215;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A215024 Decimal equivalent of binary number in A215022.
 * @author Gregory Morse
 */
public class A215024 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A215024() {
    super(0, new A215022(), n -> new Z(n.toString(), 2));
  }
}
