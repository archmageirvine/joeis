package irvine.oeis.a316;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a003.A003644;

/**
 * A316743 Discriminants of imaginary fields whose class group has exponent 2, negated.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A316743 extends FiniteSequence {

  /** Construct the sequence. */
  public A316743() {
    super(1, FINITE, new int[0]);
    final A003644 fields = new A003644();
    Z d;
    while ((d = fields.next()) != null) {
      if (Functions.OMEGA.i(d) > 1) {
        add(d);
      }
    }
  }
}
