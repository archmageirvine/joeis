package irvine.oeis.a282;

import irvine.math.z.Z;
import irvine.oeis.PartialSumSequence;
import irvine.oeis.a096.A096234;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A282711 a(n) is the number of terms of A003052 that are &lt;= n.
 * @author Gregory Morse
 */
public class A282711 extends PartialSumSequence {

  /** Construct the sequence. */
  public A282711() {
    super(1, new SimpleTransformSequence(new A096234().skip(1), t -> t.signum() < 0 ? Z.ONE : Z.ZERO));
  }
}
