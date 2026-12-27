package irvine.oeis.a164;

import irvine.math.z.Z;
import irvine.oeis.a001.A001358;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A164914 a(n) = A164853(n+1)/A164853(n).
 * @author Gregory Morse
 */
public class A164914 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A164914() {
    super(1, new A001358().skip(1), v -> v.isEven() ? v.divide2() : v.isSquare() ? v.sqrt() : Z.ONE);
  }
}
