package irvine.oeis.a275;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a003.A003961;

/**
 * A275721 Numbers n for which A003961(n+1) &gt; A003961(n).
 * @author Gregory Morse
 */
public class A275721 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A275721() {
    super(1, 1, new DifferenceSequence(new A003961()), v -> v.signum() > 0);
  }
}
