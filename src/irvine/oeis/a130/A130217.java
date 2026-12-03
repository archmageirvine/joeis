package irvine.oeis.a130;

import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000032;
import irvine.oeis.a003.A003617;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A130217 Smallest prime with number of digits equal to n-th Lucas number A000032(n).
 * @author Gregory Morse
 */
public class A130217 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A130217() {
    super(0, DirectSequence.create(new A003617()), new A000032());
  }
}
