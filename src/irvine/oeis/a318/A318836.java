package irvine.oeis.a318;

import irvine.oeis.a007.A007431;
import irvine.oeis.a319.A319342;

/**
 * A318836 Product_{d|n, d&lt;n, A007431(d) &gt; 0} prime(A007431(d)), where A007431 is the M\u00f6bius transform of Euler's totient function.
 * @author Gregory Morse
 */
public class A318836 extends A319342 {

  /** Construct the sequence. */
  public A318836() {
    super(new A007431().skip(), 0, true, true);
  }
}
