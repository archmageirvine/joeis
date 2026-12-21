package irvine.oeis.a244;

import irvine.oeis.Combiner;
import irvine.oeis.a007.A007318;

/**
 * A244129 Triangle read by rows: terms of a binomial decomposition of 0^(n-1) as Sum(k=0..n)T(n,k).
 * @author Gregory Morse
 */
public class A244129 extends Combiner {

  /** Construct the sequence. */
  public A244129() {
    super(1, new A244128(), new A007318().skip(), MULTIPLY);
  }
}
