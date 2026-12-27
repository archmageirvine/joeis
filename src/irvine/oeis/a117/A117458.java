package irvine.oeis.a117;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A117458 Primes and their indices such that when their respective SOD's are both prime, the SOD of the index is the nextprime of the prime SOD.
 * @author Gregory Morse
 */
public class A117458 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A117458() {
    super(1, new A117459(), k -> Functions.PRIME.z(k));
  }
}
