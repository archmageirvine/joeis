package irvine.oeis.a252;

import irvine.math.z.Z;
import irvine.oeis.a003.A003961;
import irvine.oeis.a163.A163511;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A252744 a(n) = A252742(A163511(n)).
 * @author Gregory Morse
 */
public class A252744 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A252744() {
    this(new A003961());
  }

  private A252744(final A003961 shift) {
    super(0, new A163511(), v -> shift.a(v).compareTo(v.multiply2()) > 0 ? Z.ONE : Z.ZERO);
  }
}
