package irvine.oeis.a342;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A342806 Integers m such that A342805(m) = m+3.
 * @author Gregory Morse
 */
public class A342806 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A342806() {
    super(1, 3, new A342805(), (k, n) -> n.equals(Z.valueOf(k + 3L)));
  }
}
