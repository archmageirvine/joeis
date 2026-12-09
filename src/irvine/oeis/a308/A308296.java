package irvine.oeis.a308;

import irvine.oeis.BoundedMultinomialSums;
import irvine.oeis.LambdaSequence;

/**
 * A308296 a(n) = (1/n!) * Sum_{i_1=1..n} Sum_{i_2=1..n} ... Sum_{i_n=1..n} multinomial(i_1+i_2+...+i_n; i_1, i_2, ... , i_n).
 * ... , i_n).
 * @author Gregory Morse
 */
public class A308296 extends LambdaSequence {

  /** Construct the sequence. */
  public A308296() {
    this(new BoundedMultinomialSums(1, false, true));
  }

  private A308296(final BoundedMultinomialSums model) {
    super(0, n -> {
      final int k = Math.toIntExact(n);
      return model.single(k, k);
    });
  }
}
