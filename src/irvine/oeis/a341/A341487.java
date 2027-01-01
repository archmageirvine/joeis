package irvine.oeis.a341;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A341487 Second row of A341458.
 * @author Gregory Morse
 */
public class A341487 extends LambdaSequence {

  /** Construct the sequence. */
  public A341487() {
    super(1, n -> A341458.product(Z.TWO, Z.valueOf(n)));
  }
}
