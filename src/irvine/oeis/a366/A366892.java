package irvine.oeis.a366;

import irvine.math.z.Z;
import irvine.oeis.MultiplicativeSequence;
import irvine.oeis.a163.A163511;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A366892 a(n) = A336652(A163511(n)).
 * @author Gregory Morse
 */
public class A366892 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A366892() {
    super(0, new A163511(), new MultiplicativeSequence(1, (p, e) -> p.equals(Z.TWO) ? Z.ONE : p.multiply(p.pow(e).subtract(1)).divide(p.subtract(1)))::a);
  }
}
