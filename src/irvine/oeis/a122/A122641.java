package irvine.oeis.a122;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A122641 {2n+1}_n.
 * @author Gregory Morse
 */
public class A122641 extends LambdaSequence {

  /** Construct the sequence. */
  public A122641() {
    super(1, n -> A122618.read(Z.valueOf(n).multiply2().add(1), Z.valueOf(n)));
  }
}
