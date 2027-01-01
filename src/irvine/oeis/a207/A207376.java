package irvine.oeis.a207;

import irvine.oeis.a033.A033676;
import irvine.oeis.a033.A033677;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A207376 Sum of central divisors of n.
 * @author Gregory Morse
 */
public class A207376 extends PairTransformSequence {

  /** Construct the sequence. */
  public A207376() {
    super(1, new A033676(), new A033677(), (n, d, e) -> d.equals(e) ? d : d.add(e));
  }
}
