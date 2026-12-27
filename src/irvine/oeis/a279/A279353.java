package irvine.oeis.a279;

import irvine.math.z.Z;
import irvine.oeis.Combiner;
import irvine.oeis.a055.A055938;

/**
 * A279353 a(n) = A055938(n+1) XOR A055938(n).
 * @author Gregory Morse
 */
public class A279353 extends Combiner {

  /** Construct the sequence. */
  public A279353() {
    super(1, new A055938(), new A055938().skip(), Z::xor);
  }
}
