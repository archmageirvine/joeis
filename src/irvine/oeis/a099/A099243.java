package irvine.oeis.a099;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A099243 A variation on Flavius's sieve (A000960): Start with the primes; at the k-th sieving step, remove every p-th term of the sequence remaining after the (k-1)-st sieving step, where p is the k-th prime; iterate.
 * @author Gregory Morse
 */
public class A099243 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A099243() {
    super(1, new A099204(), x -> Functions.PRIME.z(x));
  }
}
