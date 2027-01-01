package irvine.oeis.a134;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001358;

/**
 * A134622 Products pq ("semiprimes") of two primes p and q &gt;= p such that q+2 is a prime.
 * @author Gregory Morse
 */
public class A134622 extends FilterSequence {

  /** Construct the sequence. */
  public A134622() {
    super(1, new A001358(), k -> Functions.GPF.z(k).add(2).isProbablePrime());
  }
}
