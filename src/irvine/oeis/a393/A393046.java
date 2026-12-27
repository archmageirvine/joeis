package irvine.oeis.a393;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;

/**
 * A393046 Numbers whose smallest prime factor is not 5, while the least prime not dividing their arithmetic derivative is 5.
 * @author Gregory Morse
 */
public class A393046 extends FilterSequence {

  /** Construct the sequence. */
  public A393046() {
    super(1, new A393045(), k -> Functions.LPF.z(k).intValueExact() != 5);
  }
}
