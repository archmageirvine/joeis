package irvine.oeis.a319;

import irvine.oeis.a001.A001477;
import irvine.oeis.base.BinaryWordResistance;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A319419 In binary expansion of n, delete one symbol from each run. Set a(n)=-1 if the result is the empty string.
 * @author Gregory Morse
 */
public class A319419 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A319419() {
    super(0, new A001477(), BinaryWordResistance::shortenRuns);
  }
}
