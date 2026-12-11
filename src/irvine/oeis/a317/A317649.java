package irvine.oeis.a317;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a033.A033948;

/**
 * A317649 Numbers whose least primitive root is an odd prime.
 * @author Gregory Morse
 */
public class A317649 extends FilterSequence {

  /** Construct the sequence. */
  public A317649() {
    super(1, new A033948(), A317649::oddPrimeRoot);
  }

  private static boolean oddPrimeRoot(final Z n) {
    final Z r = Functions.LEAST_PRIMITIVE_ROOT.z(n);
    return r.isOdd() && r.isProbablePrime();
  }
}
