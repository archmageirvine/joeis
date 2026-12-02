package irvine.oeis.a160;

import irvine.math.z.Z;
import irvine.oeis.a087.A087320;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A160400 a(n) is the smallest positive integer such that a(n)*n = j^k, for some j (j&gt;=1) and k (k&gt;=2).
 * @author Gregory Morse
 */
public class A160400 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A160400() {
    super(1, new A087320(), (n, v) -> v.divide(Z.valueOf(n)));
  }
}
