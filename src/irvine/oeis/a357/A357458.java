package irvine.oeis.a357;

import irvine.oeis.a325.A325033;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A357458 First differences of A325033 = "Sum of sums of the multiset of prime indices of each prime index of n.".
 * @author Gregory Morse
 */
public class A357458 extends PairTransformSequence {

  /** Construct the sequence. */
  public A357458() {
    super(1, new A325033(), new A325033().skip(), (n, u, v) -> v.subtract(u));
  }
}
