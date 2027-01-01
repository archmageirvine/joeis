package irvine.oeis.a285;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A285708 a(n) = n / A285707(n).
 * @author Gregory Morse
 */
public class A285708 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A285708() {
    super(1, new A285707(), (n, v) -> Z.valueOf(n).divide(v));
  }
}
