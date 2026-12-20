package irvine.oeis.a087;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A087833 a(n)*primorial(2423)+1 is prime.
 * @author Sean A. Irvine
 */
public class A087833 extends FilterNumberSequence {

  private static final Z PRIMORIAL = Functions.PRIMORIAL.z(2423);

  /** Construct the sequence. */
  public A087833() {
    super(1, 210, k -> PRIMORIAL.multiply(k).add(1).isProbablePrime());
  }
}
