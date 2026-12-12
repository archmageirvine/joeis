package irvine.oeis.a322;

import irvine.math.function.Functions;
import irvine.oeis.a006.A006881;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A322551 Primes indexed by squarefree semiprimes.
 * @author Gregory Morse
 */
public class A322551 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A322551() {
    super(1, new A006881(), Functions.PRIME::z);
  }
}
