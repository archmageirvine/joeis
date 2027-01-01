package irvine.oeis.a347;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a187.A187795;

/**
 * A347935 Numbers k such that A187795(k) &gt; 2*k.
 * @author Gregory Morse
 */
public class A347935 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A347935() {
    super(1, 1, new A187795(), (k, v) -> v.compareTo(Z.valueOf(2L * k)) > 0);
  }
}
