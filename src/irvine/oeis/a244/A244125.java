package irvine.oeis.a244;

import irvine.oeis.Combiner;
import irvine.oeis.a007.A007318;

/**
 * A244125 Triangle read by rows: terms T(n,k) of a binomial decomposition of 2^n-1 as Sum(k=0..n)T(n,k).
 * @author Gregory Morse
 */
public class A244125 extends Combiner {

  /** Construct the sequence. */
  public A244125() {
    super(0, new A244124(), new A007318(), MULTIPLY);
  }
}
