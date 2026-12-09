package irvine.oeis.a308;

import irvine.oeis.BoundedMultinomialSums;
import irvine.oeis.LambdaSequence;

/**
 * A308294 a(n) = Sum_{i_1=0..3} Sum_{i_2=0..3} ... Sum_{i_n=0..3} multinomial(i_1+i_2+...+i_n; i_1, i_2, ... , i_n).
 * i_n).
 * @author Gregory Morse
 */
public class A308294 extends LambdaSequence {

  /** Construct the sequence. */
  public A308294() {
    this(new BoundedMultinomialSums(0, false, false));
  }

  private A308294(final BoundedMultinomialSums model) {
    super(0, n -> model.sum(3, Math.toIntExact(n)));
  }
}
