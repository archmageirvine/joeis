package irvine.oeis.a402;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.RestrictedPrimeExponentSequence;

/**
 * A402946 Cubefull numbers k such that there exists a nondivisor prime q smaller than the greatest prime factor gpf(k).
 * @author Gregory Morse
 */
public class A402946 extends FilterSequence {

  /** Construct the sequence. */
  public A402946() {
    super(1, new RestrictedPrimeExponentSequence(1, new A000027().skip(2)).skip(), k -> Functions.PRIME_PI.z(Functions.GPF.z(k)).compareTo(Functions.OMEGA.z(k)) > 0);
  }
}
