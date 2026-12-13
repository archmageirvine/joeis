package irvine.oeis.a095;

import irvine.math.z.Z;
import irvine.math.z.Zeckendorf;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A095733 Zeckendorf-expansion A014417(p) of primes p for which this expansion is palindromic.
 * @author Gregory Morse
 */
public class A095733 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A095733() {
    super(1, new A095730(), p -> new Z(Zeckendorf.encode(p).toString(2)));
  }
}
