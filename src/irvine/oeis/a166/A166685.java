package irvine.oeis.a166;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a141.A141468;
import irvine.oeis.recur.FixedWindowSums;

/**
 * A166685 Odd numbers that are the sum of two consecutive nonprimes.
 * @author Gregory Morse
 */
public class A166685 extends FilterSequence {

  /** Construct the sequence. */
  public A166685() {
    super(1, new FixedWindowSums(new A141468(), 2), Z::isOdd);
  }
}
