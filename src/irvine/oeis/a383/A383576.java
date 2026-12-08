package irvine.oeis.a383;

import irvine.math.z.Z;
import irvine.oeis.a382.A382883;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A383576 Characteristic function of numbers of the form k = m^e, where m is squarefree and (-1)^omega(k) = -mu(e).
 * @author Gregory Morse
 */
public class A383576 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A383576() {
    super(1, new A382883(), k -> k.equals(Z.NEG_ONE) ? Z.ONE : Z.ZERO);
  }
}
