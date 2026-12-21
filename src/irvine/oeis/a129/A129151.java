package irvine.oeis.a129;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;

/**
 * A129151 The n-th arithmetic derivative of 3^4.
 * @author Gregory Morse
 */
public class A129151 extends LambdaSequence {

  /** Construct the sequence. */
  public A129151() {
    this(DirectSequence.forceCreate(0, new A129285()));
  }

  private A129151(final DirectSequence a129285) {
    super(0, n -> a129285.a(Z.valueOf(n)).multiply(Z.THREE.pow(3)));
  }
}
