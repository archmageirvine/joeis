package irvine.oeis.a087;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001359;

/**
 * A087858 Lesser of twin primes p such that 2^p-1 is prime.
 * @author Sean A. Irvine
 */
public class A087858 extends FilterSequence {

  /** Construct the sequence. */
  public A087858() {
    super(new A001359(), p -> Z.ONE.shiftLeft(p.longValueExact()).subtract(1).isProbablePrime());
  }
}
