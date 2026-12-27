package irvine.oeis.a122;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A122642 {2n}_{2n}.
 * @author Gregory Morse
 */
public class A122642 extends LambdaSequence {

  /** Construct the sequence. */
  public A122642() {
    super(1, n -> A122618.read(Z.valueOf(n).multiply2()));
  }
}
