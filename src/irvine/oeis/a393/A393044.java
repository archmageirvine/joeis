package irvine.oeis.a393;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;

/**
 * A393044 Numbers whose smallest prime factor is not 3, while the least prime not dividing their arithmetic derivative is 3.
 * @author Gregory Morse
 */
public class A393044 extends FilterSequence {

  /** Construct the sequence. */
  public A393044() {
    super(1, new A393043(), k -> Functions.LPF.z(k).intValueExact() != 3);
  }
}
