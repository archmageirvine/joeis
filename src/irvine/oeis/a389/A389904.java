package irvine.oeis.a389;

import irvine.math.z.Z;
import irvine.oeis.a059.A059894;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A389904 a(n) = min(n, A059894(n)).
 * @author Gregory Morse
 */
public class A389904 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A389904() {
    super(1, new A059894(), (n, v) -> Z.valueOf(n).min(v));
  }
}
