package irvine.oeis.a349;

import irvine.math.z.Z;
import irvine.oeis.a344.A344560;
import irvine.oeis.transform.MobiusTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A349002 The number of Lyndon words of size n from an alphabet of 4 letters and 1st, 2nd and 3rd letter of the alphabet with equal frequency in the words.
 * @author Gregory Morse
 */
public class A349002 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A349002() {
    super(0, new MobiusTransformSequence(0, new A344560(), 1, Z.ONE), (n, t) -> n == 0 ? t : t.divide(n));
  }
}
