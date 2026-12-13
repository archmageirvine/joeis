package irvine.oeis.a163;

import irvine.math.z.Z;
import irvine.oeis.HilbertCycles;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A163892 Distinct values in A163890 in the order of appearance.
 * @author Gregory Morse
 */
public class A163892 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A163892() {
    super(new A163891(), n -> Z.valueOf(HilbertCycles.length(n.longValueExact())));
  }
}
