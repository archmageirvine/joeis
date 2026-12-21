package irvine.oeis.a244;

import irvine.oeis.Combiner;
import irvine.oeis.a007.A007318;

/**
 * A244131 Triangle read by rows: terms T(n,k) of a binomial decomposition of n as Sum(k=0..n)T(n,k).
 * @author Gregory Morse
 */
public class A244131 extends Combiner {

  /** Construct the sequence. */
  public A244131() {
    super(0, new A244130(), new A007318(), MULTIPLY);
  }
}
