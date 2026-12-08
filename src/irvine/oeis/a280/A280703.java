package irvine.oeis.a280;

import irvine.math.z.Z;
import irvine.oeis.a003.A003961;
import irvine.oeis.a250.A250469;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A280703 a(n) = A003961(n) / A280702(n) = A003961(n) / gcd(A003961(n),A250469(n)).
 * @author Gregory Morse
 */
public class A280703 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A280703() {
    this(new A003961());
  }

  private A280703(final A003961 ordinary) {
    super(new A250469(), (n, v) -> {
      final Z shifted = ordinary.a(n);
      return shifted.divide(shifted.gcd(v));
    });
  }
}
