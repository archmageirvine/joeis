package irvine.oeis.a122;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A122620 a(n) = n_{n+1}.
 * @author Gregory Morse
 */
public class A122620 extends LambdaSequence {

  /** Construct the sequence. */
  public A122620() {
    super(1, n -> A122618.read(Z.valueOf(n), Z.valueOf(n).add(1)));
  }
}
