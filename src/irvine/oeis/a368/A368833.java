package irvine.oeis.a368;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;
import irvine.oeis.a037.A037143;
import irvine.oeis.closure.PrimeMultiplicativeClosureSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A368833 Numbers whose prime indices are not 1, prime, or semiprime.
 * @author Gregory Morse
 */
public class A368833 extends ComplementSequence {

  /** Construct the sequence. */
  public A368833() {
    super(1, Z.ONE, new PrimeMultiplicativeClosureSequence(1, new SimpleTransformSequence(new A037143(), Functions.PRIME::z)));
  }
}
