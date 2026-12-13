package irvine.oeis.a175;

import irvine.math.z.BinaryRunType;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A175096
 * @author Gregory Morse
 */
public class A175096 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A175096() {
    super(1, new A000027(), n -> BinaryRunType.count(n).shiftLeft(n.isEven() ? 1 : 0));
  }
}
