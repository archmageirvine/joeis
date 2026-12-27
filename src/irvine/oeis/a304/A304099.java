package irvine.oeis.a304;

import irvine.math.function.Functions;
import irvine.oeis.a282.A282291;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A304099 Number of prime divisors (counted with multiplicity) in terms of A282291.
 * @author Gregory Morse
 */
public class A304099 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A304099() {
    super(1, new A282291(), Functions.BIG_OMEGA::z);
  }
}
