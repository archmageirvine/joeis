package irvine.oeis.a308;

import irvine.oeis.BoundedMultinomialSums;
import irvine.oeis.LambdaSequence;

/**
 * A308323 a(n) = Sum_{i_1=0..n} Sum_{i_2=0..n} ... Sum_{i_n=0..n} (-1)^(i_1 + i_2 + ... + i_n) * multinomial(i_1 + i_2 + ... + i_n; i_1, i_2, ..., i_n).
 * i_2 + ... + i_n; i_1, i_2, ..., i_n).
 * @author Gregory Morse
 */
public class A308323 extends LambdaSequence {

  /** Construct the sequence. */
  public A308323() {
    this(new BoundedMultinomialSums(0, true, false));
  }

  private A308323(final BoundedMultinomialSums model) {
    super(0, n -> {
      final int k = Math.toIntExact(n);
      return model.single(k, k);
    });
  }
}
