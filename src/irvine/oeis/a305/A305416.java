package irvine.oeis.a305;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a003.A003644;

/**
 * A305416 Negated discriminants of imaginary quadratic number fields whose class group is isomorphic to the Klein 8-group, C_2 x C_2 x C_2.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A305416 extends FiniteSequence {

  /** Construct the sequence. */
  public A305416() {
    super(1, FINITE, new int[0]);
    final A003644 fields = new A003644();
    Z d;
    while ((d = fields.next()) != null) {
      if (Functions.OMEGA.i(d) == 4) {
        add(d);
      }
    }
  }
}
