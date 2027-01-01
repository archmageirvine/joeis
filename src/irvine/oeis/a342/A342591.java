package irvine.oeis.a342;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a340.A340740;

/**
 * A342591 Numbers k such that A340740(k) &lt;= k.
 * @author Gregory Morse
 */
public class A342591 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A342591() {
    super(1, 1, new A340740(), (k, v) -> v.compareTo(Z.valueOf(k)) <= 0);
  }
}
