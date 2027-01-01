package irvine.oeis.a357;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a162.A162296;

/**
 * A357605 Numbers k such that A162296(k) &gt; 2*k.
 * @author Gregory Morse
 */
public class A357605 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A357605() {
    super(1, 1, new A162296(), (k, v) -> v.compareTo(Z.valueOf(2L * k)) > 0);
  }
}
