package irvine.oeis.a161;

import irvine.math.z.BinaryRunType;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A161819
 * @author Gregory Morse
 */
public class A161819 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A161819() {
    super(1, new A000027(), n -> BinaryRunType.successor(n, true));
  }
}
