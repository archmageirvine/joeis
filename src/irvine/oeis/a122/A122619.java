package irvine.oeis.a122;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A122619 n_{2n}.
 * @author Gregory Morse
 */
public class A122619 extends LambdaSequence {

  /** Construct the sequence. */
  public A122619() {
    super(1, n -> A122618.read(Z.valueOf(n), Z.valueOf(n).multiply2()));
  }
}
