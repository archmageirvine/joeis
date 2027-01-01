package irvine.oeis.a346;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a108.A108569;

/**
 * A346277 Primitive terms of A108569.
 * @author Gregory Morse
 */
public class A346277 extends FilterSequence {

  /** Construct the sequence. */
  public A346277() {
    super(1, new A108569(), k -> {
      if (k.isOdd()) {
        return false;
      }
      final Z h = k.divide2();
      final Z phi = Functions.PHI.z(h);
      return !phi.equals(Functions.PHI.z(h.add(phi)));
    });
  }
}
