package irvine.oeis.a308;

import irvine.oeis.BoundedMultinomialSums;
import irvine.oeis.LambdaSequence;

/**
 * A308295 a(n) = Sum_{i_1=0..4} Sum_{i_2=0..4} ... Sum_{i_n=0..4} multinomial(i_1 + i_2 + ... + i_n; i_1, i_2, ..., i_n).
 * i_n).
 * @author Gregory Morse
 */
public class A308295 extends LambdaSequence {

  /** Construct the sequence. */
  public A308295() {
    this(new BoundedMultinomialSums(0, false, false));
  }

  private A308295(final BoundedMultinomialSums model) {
    super(0, n -> model.sum(4, Math.toIntExact(n)));
  }
}
