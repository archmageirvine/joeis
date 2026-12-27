package irvine.oeis.a265;

import irvine.math.z.Z;
import irvine.oeis.a000.A000587;
import irvine.oeis.transform.EgfExponentialTransform;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A265023 Second order complementary Bell numbers.
 * @author Gregory Morse
 */
public class A265023 extends EgfExponentialTransform {

  /** Construct the sequence. */
  public A265023() {
    super(new SimpleTransformSequence(new A000587(), Z::negate));
  }
}
