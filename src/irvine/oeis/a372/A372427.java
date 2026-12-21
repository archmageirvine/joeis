package irvine.oeis.a372;

import irvine.oeis.Combiner;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a029.A029931;
import irvine.oeis.a056.A056239;

/**
 * A372427 Numbers whose binary indices and prime indices have the same sum.
 * @author Gregory Morse
 */
public class A372427 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A372427() {
    super(1, 1, new Combiner(1, new A029931().skip(), new A056239(), Combiner.SUBTRACT), 0);
  }
}
