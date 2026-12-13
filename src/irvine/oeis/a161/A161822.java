package irvine.oeis.a161;

import irvine.math.z.BinaryRunType;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A161822
 * @author Gregory Morse
 */
public class A161822 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A161822() {
    super(1, new A000027(), n -> BinaryRunType.least(n, false));
  }
}
