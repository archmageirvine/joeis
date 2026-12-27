package irvine.oeis.a122;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A122667 a(n) = d(n)_d(n) = A122618(d(n)), where d = A000005, and A122618 = "n read in base n".
 * @author Gregory Morse
 */
public class A122667 extends LambdaSequence {

  /** Construct the sequence. */
  public A122667() {
    super(1, n -> A122618.read(Functions.SIGMA0.z(n)));
  }
}
