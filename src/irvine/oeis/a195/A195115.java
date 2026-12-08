package irvine.oeis.a195;

import irvine.oeis.InsertionFractalSequence;
import irvine.oeis.PrependSequence;
import irvine.oeis.a002.A002260;

/**
 * A195115 Inverse permutation of A195114; every positive integer occurs exactly once.
 * @author Gregory Morse
 */
public class A195115 extends InsertionFractalSequence {

  /** Construct the sequence. */
  public A195115() {
    super(new PrependSequence(1, new A002260().skip(3), 1), Mode.INVERSE);
  }
}
