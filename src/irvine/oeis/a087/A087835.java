package irvine.oeis.a087;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A087835 a(n)*primorial(2777)-1 is prime.
 * @author Sean A. Irvine
 */
public class A087835 extends FilterNumberSequence {

  private static final Z PRIMORIAL = Functions.PRIMORIAL.z(2777);

  /** Construct the sequence. */
  public A087835() {
    super(1, 340, k -> PRIMORIAL.multiply(k).subtract(1).isProbablePrime());
  }
}
