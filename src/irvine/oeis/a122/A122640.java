package irvine.oeis.a122;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A122640 a(n) = {2n}_n.
 * @author Gregory Morse
 */
public class A122640 extends LambdaSequence {

  /** Construct the sequence. */
  public A122640() {
    super(1, n -> A122618.read(Z.valueOf(n).multiply2(), Z.valueOf(n)));
  }
}
