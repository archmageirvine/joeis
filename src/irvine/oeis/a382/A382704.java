package irvine.oeis.a382;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a064.A064413;

/**
 * A382704 Indices k where b(k) &lt; k, where b is the EKG sequence A064413.
 * @author Gregory Morse
 */
public class A382704 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A382704() {
    super(1, 1, new A064413(), (n, t) -> t.compareTo(Z.valueOf(n)) < 0);
  }
}
