package irvine.oeis.a175;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A175546 Primes p such that sod(p)=2*sod(nextprime(p)).
 * @author Gregory Morse
 */
public class A175546 extends FilterSequence {

  /** Construct the sequence. */
  public A175546() {
    super(1, new A000040(), p -> Functions.DIGIT_SUM.z(p).equals(Functions.DIGIT_SUM.z(Functions.NEXT_PRIME.z(p)).multiply2()));
  }
}
