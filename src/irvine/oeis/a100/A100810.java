package irvine.oeis.a100;

import irvine.math.z.Z;
import irvine.oeis.a001.A001223;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A100810 a(n) = 0 if prime(n) + 2 = prime(n+1), otherwise 1.
 * @author Gregory Morse
 */
public class A100810 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A100810() {
    super(1, new A001223(), d -> Z.TWO.equals(d) ? Z.ZERO : Z.ONE);
  }
}
