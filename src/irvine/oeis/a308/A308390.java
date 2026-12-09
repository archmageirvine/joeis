package irvine.oeis.a308;

import irvine.oeis.BoundedMultinomialSums;
import irvine.oeis.LambdaSequence;

/**
 * A308390 a(n) = (1/n!) * Sum_{i_1=1..5} Sum_{i_2=1..5} ... Sum_{i_n=1..5} (-1)^(i_1 + i_2 + ... + i_n) * multinomial(i_1 + i_2 + ... + i_n; i_1, i_2, ..., i_n).
 * multinomial(i_1 + i_2 + ... + i_n; i_1, i_2, ..., i_n).
 * @author Gregory Morse
 */
public class A308390 extends LambdaSequence {

  /** Construct the sequence. */
  public A308390() {
    this(new BoundedMultinomialSums(1, true, true));
  }

  private A308390(final BoundedMultinomialSums model) {
    super(0, n -> model.sum(5, Math.toIntExact(n)));
  }
}
