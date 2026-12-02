package irvine.oeis.a308;

import irvine.oeis.a007.A007290;
import irvine.oeis.a316.A316322;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A308731 a(n) is the sum of the terms of the symmetric square array defined by M(i,j) = prime(i)+i-j for i &gt;= j and M(i,j) = M(j,i) if i &lt; j.
 * @author Gregory Morse
 */
public class A308731 extends PairTransformSequence {

  /** Construct the sequence. */
  public A308731() {
    super(1, new A316322(), new A007290().skip(2), (n, u, v) -> u.add(v));
  }
}
