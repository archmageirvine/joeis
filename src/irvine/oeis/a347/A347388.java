package irvine.oeis.a347;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A347388 First 3-smooth number reached by iterating Dedekind psi.
 * @author Gregory Morse
 */
public class A347388 extends LambdaSequence {

  /** Construct the sequence. */
  public A347388() {
    super(1, A347388::first);
  }

  private static Z first(final long k) {
    Z n = Z.valueOf(k);
    // For a largest prime p greater than 3, factors of p+1 are all
    // smaller than p. Each step drops its exponent by one.
    while (Functions.GPF.z(n).compareTo(Z.THREE) > 0) {
      n = Functions.DEDEKIND_PSI.z(n);
    }
    return n;
  }
}
