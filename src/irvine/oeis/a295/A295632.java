package irvine.oeis.a295;

import irvine.oeis.a001.A001055;
import irvine.oeis.transform.DirichletProductTransform;

/**
 * A295632 Write 1/Product_{n &gt; 1}(1 - 1/n^s) in the form Product_{n &gt; 1}(1 + a(n)/n^s).
 * @author Gregory Morse
 */
public class A295632 extends DirichletProductTransform {

  /** Construct the sequence. */
  public A295632() {
    super(new A001055().skip(), false);
  }
}
