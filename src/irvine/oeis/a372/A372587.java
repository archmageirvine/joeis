package irvine.oeis.a372;

import irvine.oeis.Combiner;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a029.A029931;
import irvine.oeis.a056.A056239;

/**
 * A372587 Numbers k such that (sum of binary indices of k) + (sum of prime indices of k) is even.
 * @author Gregory Morse
 */
public class A372587 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A372587() {
    super(1, 1, new Combiner(1, new A029931().skip(), new A056239(), Combiner.ADD), v -> !v.testBit(0));
  }
}
