package irvine.oeis.a087;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A087837 a(n)*primorial(2749)+1 is prime.
 * @author Sean A. Irvine
 */
public class A087837 extends FilterNumberSequence {

  private static final Z PRIMORIAL = Functions.PRIMORIAL.z(2749);

  /** Construct the sequence. */
  public A087837() {
    super(1, 1016, k -> PRIMORIAL.multiply(k).add(1).isProbablePrime());
  }
}
