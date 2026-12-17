package irvine.oeis.a387;

import irvine.math.z.Z;
import irvine.oeis.Combiner;
import irvine.oeis.PartMultiplicityLimits;
import irvine.oeis.a000.A000041;

/**
 * A387578 Number of integer partitions of n such that for some part k the multiplicity of k exceeds k.
 * @author Gregory Morse
 */
public class A387578 extends Combiner {

  /** Construct the sequence. */
  public A387578() {
    super(0, new A000041(), new PartMultiplicityLimits(Z::valueOf, false, true), SUBTRACT);
  }
}
