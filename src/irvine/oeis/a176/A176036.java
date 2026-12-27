package irvine.oeis.a176;

import irvine.oeis.Combiner;

/**
 * A176036 Absolute values of A176035(n)-A176034(n).
 * @author Gregory Morse
 */
public class A176036 extends Combiner {

  /** Construct the sequence. */
  public A176036() {
    super(1, new A176035(), new A176034(), (x, y) -> x.subtract(y).abs());
  }
}
