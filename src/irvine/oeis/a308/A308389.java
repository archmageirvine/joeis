package irvine.oeis.a308;

import irvine.oeis.BoundedMultinomialSums;
import irvine.oeis.LambdaSequence;

/**
 * A308389 a(n) = (1/n!) * Sum_{i_1=1..4} Sum_{i_2=1..4} ... Sum_{i_n=1..4} (-1)^(i_1 + i_2 + ... + i_n) * multinomial(i_1 + i_2 + ... + i_n; i_1, i_2, ..., i_n).
 * multinomial(i_1 + i_2 + ... + i_n; i_1, i_2, ..., i_n).
 * @author Gregory Morse
 */
public class A308389 extends LambdaSequence {

  /** Construct the sequence. */
  public A308389() {
    this(new BoundedMultinomialSums(1, true, true));
  }

  private A308389(final BoundedMultinomialSums model) {
    super(0, n -> model.sum(4, Math.toIntExact(n)));
  }
}
