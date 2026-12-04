package irvine.oeis.a354;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A354993 a(n) = 1 if A344005(d) &lt; A344005(n) for all the proper divisors d of n, otherwise 0. Here A344005(n) is the smallest positive integer m such that n divides m*(m+1).
 * is the smallest positive integer m such that n divides m*(m+1).
 * @author Gregory Morse
 */
public class A354993 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A354993() {
    super(1, new A354991(), v -> Z.ONE.equals(v) ? Z.ONE : Z.ZERO);
  }
}
