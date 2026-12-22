package irvine.oeis.a380;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.a379.A379057;

/**
 * A380313 Partial sums of A379057.
 * @author Gregory Morse
 */
public class A380313 extends PartialSumSequence {

  /** Construct the sequence. */
  public A380313() {
    super(0, new A379057());
  }
}
