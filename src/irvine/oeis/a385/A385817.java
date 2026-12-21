package irvine.oeis.a385;

import irvine.oeis.base.BinaryIndexRows;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A385817 Irregular triangle read by rows listing the lengths of maximal runs (sequences of consecutive elements increasing by 1) of binary indices, duplicate rows removed.
 * @author Gregory Morse
 */
public class A385817 extends BinaryIndexRows {

  /** Construct the sequence. */
  public A385817() {
    super(0, new SimpleTransformSequence(0, new A385890(), n -> n.subtract(1)), p -> lengths(p, true));
  }
}
