package irvine.oeis.a103;

import irvine.math.group.PrimitiveRoots;
import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A103338 Largest primitive root of numbers in sequence A103336.
 * @author Gregory Morse
 */
public class A103338 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A103338() {
    super(new A103336(), n -> Z.valueOf(new PrimitiveRoots(n.longValueExact()).greatest(r -> true)));
  }
}
