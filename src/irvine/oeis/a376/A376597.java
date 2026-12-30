package irvine.oeis.a376;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a000.A000961;

/**
 * A376597 Inflection and undulation points in the sequence of prime-powers inclusive (A000961).
 * @author Gregory Morse
 */
public class A376597 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A376597() {
    super(1, 1, new DifferenceSequence(new DifferenceSequence(new A000961())), ZERO);
  }
}
