package irvine.oeis.a328;

import irvine.oeis.Combiner;
import irvine.oeis.a229.A229140;
import irvine.oeis.a385.A385236;

/**
 * A328803 The minimum value of j + k where j and k are nonnegative integers with j^2 + k^2 = A001481(n).
 * @author Gregory Morse
 */
public class A328803 extends Combiner {

  /** Construct the sequence. */
  public A328803() {
    super(1, new A229140(), new A385236(), ADD);
  }
}
