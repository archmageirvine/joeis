package irvine.oeis.a382;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a381.A381633;

/**
 * A382075 Numbers whose prime indices can be partitioned into a set of sets with distinct sums.
 * @author Gregory Morse
 */
public class A382075 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A382075() {
    super(1, 1, new A381633(), k -> k.signum() > 0);
  }
}
