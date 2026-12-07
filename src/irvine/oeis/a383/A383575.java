package irvine.oeis.a383;

import irvine.math.z.Z;
import irvine.oeis.a382.A382883;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A383575 Characteristic function of numbers of the form k = m^e, where m is squarefree and (-1)^omega(k) = mu(e).
 * @author Gregory Morse
 */
public class A383575 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A383575() {
    super(1, new A382883(), k -> k.isOne() ? Z.ONE : Z.ZERO);
  }
}
