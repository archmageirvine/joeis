package irvine.oeis.a295;

import irvine.oeis.a002.A002033;
import irvine.oeis.transform.DirichletProductTransform;

/**
 * A295635 Write 2 - Zeta(s) in the form 1/Product_{n &gt; 1}(1 + a(n)/n^s).
 * @author Gregory Morse
 */
public class A295635 extends DirichletProductTransform {

  /** Construct the sequence. */
  public A295635() {
    super(new A002033().skip(), false);
  }
}
