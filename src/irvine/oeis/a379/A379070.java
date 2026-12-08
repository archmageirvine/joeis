package irvine.oeis.a379;

import irvine.math.z.Z;
import irvine.oeis.a377.A377091;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A379070 a(n) = |A377091(n)|.
 * @author Gregory Morse
 */
public class A379070 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A379070() {
    super(0, new A377091(), Z::abs);
  }
}
