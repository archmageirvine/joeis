package irvine.oeis.a342;

import irvine.math.z.Z;
import irvine.oeis.a143.A143771;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A342918 a(n) = (1+n) / A143771(n).
 * @author Gregory Morse
 */
public class A342918 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A342918() {
    super(1, new A143771(), (n, v) -> Z.valueOf(n + 1L).divide(v));
  }
}
