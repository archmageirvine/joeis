package irvine.oeis.a371;

import irvine.math.function.Functions;
import irvine.oeis.a109.A109735;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A371909 Number of divisors of the partial sums of A109890.
 * @author Gregory Morse
 */
public class A371909 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A371909() {
    super(1, new A109735(), Functions.SIGMA0::z);
  }
}
