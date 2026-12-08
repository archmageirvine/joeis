package irvine.oeis.a100;

import irvine.oeis.LambdaSequence;

/**
 * A100937 Main diagonal of symmetric square array A100936.
 * @author Gregory Morse
 */
public class A100937 extends LambdaSequence {

  /** Construct the sequence. */
  public A100937() {
    this(new A100936());
  }

  private A100937(final A100936 model) {
    super(0, n -> model.a(n, n));
  }
}
