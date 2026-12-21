package irvine.oeis.a180;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A180931 Primes p such that their product for the successive prime plus one added to one is a prime: p(i)*[p(i+1)+1]+1 gives a prime.
 * @author Gregory Morse
 */
public class A180931 extends FilterSequence {

  /** Construct the sequence. */
  public A180931() {
    super(1, new A000040(), n -> n.multiply(Functions.NEXT_PRIME.z(n).add(1)).add(1).abs().isProbablePrime());
  }
}
