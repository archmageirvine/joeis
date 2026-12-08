package irvine.oeis.a252;

import irvine.math.z.Z;
import irvine.oeis.a003.A003961;
import irvine.oeis.a005.A005940;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A252743 a(n) = A252742(A005940(1+n)).
 * @author Gregory Morse
 */
public class A252743 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A252743() {
    this(new A003961());
  }

  private A252743(final A003961 shift) {
    super(0, new A005940(), v -> shift.a(v).compareTo(v.multiply2()) > 0 ? Z.ONE : Z.ZERO);
  }
}
