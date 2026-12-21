package irvine.oeis.a385;

import irvine.oeis.base.BinaryIndexRows;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A385886 Irregular triangle read by rows listing the lengths of maximal anti-runs (sequences of distinct consecutive elements increasing by more than 1) of binary indices, duplicate rows removed.
 * @author Gregory Morse
 */
public class A385886 extends BinaryIndexRows {

  /** Construct the sequence. */
  public A385886() {
    super(0, new SimpleTransformSequence(0, new A385890(), n -> n.subtract(1)), p -> lengths(p, false));
  }
}
