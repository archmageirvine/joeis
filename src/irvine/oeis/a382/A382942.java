package irvine.oeis.a382;

import irvine.oeis.PartialSumSequence;

/**
 * A382942 a(n) = Sum_{k=1..n} A382883(k).
 * @author Gregory Morse
 */
public class A382942 extends PartialSumSequence {

  /** Construct the sequence. */
  public A382942() {
    super(1, new A382883());
  }
}
