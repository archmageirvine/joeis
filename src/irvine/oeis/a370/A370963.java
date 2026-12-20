package irvine.oeis.a370;

import irvine.oeis.LambdaSequence;
import irvine.oeis.LonesumTensors;

/**
 * A370963 a(n) = number of "lonesum" n X n X n tensors.
 * @author Georg Fischer
 */
public class A370963 extends LambdaSequence {

  /** Construct the sequence. */
  public A370963() {
    super(1, n -> LonesumTensors.count(Math.toIntExact(n), false));
  }
}
