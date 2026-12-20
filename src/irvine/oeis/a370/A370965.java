package irvine.oeis.a370;

import irvine.oeis.LambdaSequence;
import irvine.oeis.LonesumTensors;

/**
 * A370965 a(n) = number of "weakly lonesum" n X n X n tensors.
 * @author Georg Fischer
 */
public class A370965 extends LambdaSequence {

  /** Construct the sequence. */
  public A370965() {
    super(1, n -> LonesumTensors.count(Math.toIntExact(n), true));
  }
}
