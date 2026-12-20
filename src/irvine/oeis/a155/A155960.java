package irvine.oeis.a155;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A155960 Squares which can be expressed as the sum of two positive cubes in at least 3 ways.
 * @author Georg Fischer
 */
public class A155960 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A155960() {
    super(1, new A155961(), Z::square);
  }
}
