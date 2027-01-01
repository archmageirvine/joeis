package irvine.oeis.a132;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.a106.A106108;

/**
 * A132199 Rowland's prime-generating sequence: first differences of A106108.
 * @author Gregory Morse
 */
public class A132199 extends DifferenceSequence {

  /** Construct the sequence. */
  public A132199() {
    super(1, new A106108());
  }
}
