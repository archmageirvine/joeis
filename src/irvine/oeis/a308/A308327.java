package irvine.oeis.a308;

import irvine.oeis.BoundedMultinomialSums;
import irvine.oeis.LambdaSequence;

/**
 * A308327 a(n) = (1/n!) * Sum_{i_1=1..n} Sum_{i_2=1..n} ... Sum_{i_n=1..n} (-1)^(i_1 + i_2 + ... + i_n) * multinomial(i_1 + i_2 + ... + i_n; i_1, i_2, ..., i_n).
 * multinomial(i_1 + i_2 + ... + i_n; i_1, i_2, ..., i_n).
 * @author Gregory Morse
 */
public class A308327 extends LambdaSequence {

  /** Construct the sequence. */
  public A308327() {
    this(new BoundedMultinomialSums(1, true, true));
  }

  private A308327(final BoundedMultinomialSums model) {
    super(0, n -> {
      final int k = Math.toIntExact(n);
      return model.single(k, k);
    });
  }
}
