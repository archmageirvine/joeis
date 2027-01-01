package irvine.oeis.a354;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a000.A000040;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A354085 Least prime q &gt; p = prime(n) such that Omega(p+q) = 3.
 * @author Gregory Morse
 */
public class A354085 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A354085() {
    super(1, new A000040(), p -> {
      Z q = p;
      do {
        q = Functions.NEXT_PRIME.z(q);
      } while (Functions.BIG_OMEGA.i(p.add(q)) != 3);
      return q;
    });
  }
}
