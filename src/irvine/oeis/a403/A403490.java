package irvine.oeis.a403;

import irvine.math.z.Z;
import irvine.oeis.a000.A000032;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A403490 Exponent of the highest power of 2 dividing the n-th Lucas number A000032(n).
 * @author Gregory Morse
 */
public class A403490 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A403490() {
    super(0, new A000032(), v -> Z.valueOf(v.getLowestSetBit()));
  }
}
