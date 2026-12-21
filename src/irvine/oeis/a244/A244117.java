package irvine.oeis.a244;

import irvine.oeis.Combiner;
import irvine.oeis.a007.A007318;

/**
 * A244117 Triangle read by rows: terms of a binomial decomposition of 1 as Sum(k=0..n)T(n,k).
 * @author Gregory Morse
 */
public class A244117 extends Combiner {

  /** Construct the sequence. */
  public A244117() {
    super(0, new A244116(), new A007318(), MULTIPLY);
  }
}
