package irvine.oeis.a103;

import irvine.math.group.PrimitiveRoots;
import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A103337 Smallest primitive root of numbers in sequence A103335.
 * @author Gregory Morse
 */
public class A103337 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A103337() {
    super(new A103335(), n -> Z.valueOf(new PrimitiveRoots(n.longValueExact()).least(r -> true)));
  }
}
