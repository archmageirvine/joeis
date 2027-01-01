package irvine.oeis.a346;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a051.A051487;

/**
 * A346694 Primitive terms of A051487.
 * @author Gregory Morse
 */
public class A346694 extends FilterSequence {

  /** Construct the sequence. */
  public A346694() {
    super(1, new A051487(), k -> {
      if (k.compareTo(Z.TWO) <= 0 || k.isOdd()) {
        return k.compareTo(Z.TWO) > 0;
      }
      final Z h = k.divide2();
      final Z phi = Functions.PHI.z(h);
      return !phi.equals(Functions.PHI.z(h.subtract(phi)));
    });
  }
}
