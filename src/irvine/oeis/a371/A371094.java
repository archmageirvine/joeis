package irvine.oeis.a371;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A371094 a(n) = m*(2^e) + ((4^e)-1)/3, where m = 3n+1, and e is the 2-adic valuation of m.
 * @author Gregory Morse
 */
public class A371094 extends LambdaSequence {

  /** Construct the sequence. */
  public A371094() {
    super(0, k -> CollatzBinaryExpansion.stretch(Z.valueOf(k).multiply(3).add(1)));
  }
}
