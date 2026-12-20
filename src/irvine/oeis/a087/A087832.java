package irvine.oeis.a087;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A087832 Numbers k such that k*primorial(2473)-1 is prime.
 * @author Sean A. Irvine
 */
public class A087832 extends FilterNumberSequence {

  private static final Z PRIMORIAL = Functions.PRIMORIAL.z(2473);

  /** Construct the sequence. */
  public A087832() {
    super(1, 130, k -> PRIMORIAL.multiply(k).subtract(1).isProbablePrime());
  }
}
