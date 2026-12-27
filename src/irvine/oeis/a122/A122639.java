package irvine.oeis.a122;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A122639 n_{2n+1}.
 * @author Gregory Morse
 */
public class A122639 extends LambdaSequence {

  /** Construct the sequence. */
  public A122639() {
    super(0, n -> A122618.read(Z.valueOf(n), Z.valueOf(n).multiply2().add(1)));
  }
}
