package irvine.oeis.a094;

import irvine.math.z.Z;
import irvine.oeis.a086.A086063;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A094543 Smallest perfect power of n containing n in binary representation.
 * @author Gregory Morse
 */
public class A094543 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A094543() {
    super(0, new A086063(), (k, n) -> Z.valueOf(k).pow(n.longValueExact()));
  }
}
