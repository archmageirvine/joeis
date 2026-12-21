package irvine.oeis.a244;

import irvine.oeis.Combiner;
import irvine.oeis.a007.A007318;

/**
 * A244123 Triangle read by rows: terms T(n,k) of a binomial decomposition of n^n as Sum(k=0..n)T(n,k).
 * @author Gregory Morse
 */
public class A244123 extends Combiner {

  /** Construct the sequence. */
  public A244123() {
    super(0, new A244122(), new A007318(), MULTIPLY);
  }
}
