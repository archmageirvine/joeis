package irvine.oeis.a175;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A175051 a(n) is the number of divisors of A175050(n).
 * @author Gregory Morse
 */
public class A175051 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A175051() {
    super(1, new A175050(), n -> Functions.SIGMA0.z(n));
  }
}
