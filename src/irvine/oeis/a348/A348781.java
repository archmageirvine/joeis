package irvine.oeis.a348;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.a342.A342585;

/**
 * A348781 Partial sums of A342585.
 * @author Gregory Morse
 */
public class A348781 extends PartialSumSequence {

  /** Construct the sequence. */
  public A348781() {
    super(1, new A342585());
  }
}
