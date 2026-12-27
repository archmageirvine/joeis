package irvine.oeis.a122;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A122638 a(n) = {n+1}_n.
 * @author Gregory Morse
 */
public class A122638 extends LambdaSequence {

  /** Construct the sequence. */
  public A122638() {
    super(1, n -> A122618.read(Z.valueOf(n).add(1), Z.valueOf(n)));
  }
}
